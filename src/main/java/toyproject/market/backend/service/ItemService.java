package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import toyproject.market.backend.domain.Category;
import toyproject.market.backend.domain.Discount;
import toyproject.market.backend.domain.Item;
import toyproject.market.backend.domain.ItemCategory;
import toyproject.market.backend.dto.item.ItemRequestDto;
import toyproject.market.backend.dto.item.ItemResponseDto;
import toyproject.market.backend.repository.CategoryRepository;
import toyproject.market.backend.repository.DiscountRepository;
import toyproject.market.backend.repository.ItemCategoryRepository;
import toyproject.market.backend.repository.ItemRepository;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ItemService {

    private final ItemRepository itemRepository;
    private final CategoryRepository categoryRepository;
    private final ItemCategoryRepository itemCategoryRepository;
    private final DiscountRepository discountRepository;

    /**
     * 상품 등록 (이미지 O)
     */
    @Transactional
    public Long saveItems(ItemRequestDto itemRequestDto, List<Long> categoryIds, String imageUrl) {
        Item item = new Item(itemRequestDto.getName(), itemRequestDto.getBrand(), itemRequestDto.getPrice(), itemRequestDto.getStockQuantity(), itemRequestDto.getExplains());
        item.setImageUrl(imageUrl);
        itemRepository.save(item);

        for (Long categoryId : categoryIds) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new IllegalArgumentException("카테고리를 찾을 수 없습니다."));
            item.addCategory(category);
        }

        //할인 정보가 있으면 생성
        if (itemRequestDto.getDiscountRate() != null &&
            itemRequestDto.getStartDate() != null &&
            itemRequestDto.getEndDate() != null) {

            Discount discount = Discount.create(
                    item,
                    itemRequestDto.getDiscountRate(),
                    itemRequestDto.getStartDate(),
                    itemRequestDto.getEndDate()
            );
            discountRepository.save(discount);
        }

        return item.getId();
    }

    /**
     *  이미지 저장
     */
    public String saveImage(MultipartFile image) {
        if (image.isEmpty()) {
            throw new IllegalArgumentException("이미지 파일이 비어 있습니다.");
        }

        try {
            String originalFilename = image.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String storeFileName = UUID.randomUUID().toString() + extension;

            String uploadDir = System.getProperty("user.dir") + "/upload/images";
            File dir = new File(uploadDir);
            if(!dir.exists()) dir.mkdirs();
            File saveFile = new File(dir, storeFileName);
            image.transferTo(saveFile);

            // 저장된 파일 경로 반환
            return "/images/" + storeFileName; // 또는 저장 경로에 맞는 URL

        } catch (IOException e) {
            throw new RuntimeException("이미지 저장 실패", e);
        }
    }


    /**
     *  상품 리스트 조회
     */
    public List<ItemResponseDto> findAllItemDtos() {
        return itemRepository.findAll().stream()
                .map(ItemResponseDto::new)
                .collect(Collectors.toList());
    }

    //페치조인시도
/*    public List<ItemResponseDto> findAllItemDtos() {
        return itemRepository.findAllWithCategoryAndDiscount().stream()
                .map(ItemResponseDto::new)
                .collect(Collectors.toList());
    }*/

    /**
     *  모든 상품 조회 (페이징 시도)
     */
    public Page<ItemResponseDto> findItemDtoByPage(Pageable pageable) {
        return itemRepository.findAll(pageable)
                .map(ItemResponseDto::new);
    }

    /**
     * 메인 페이지용 상품 조회
     */



    /**
     * 할인 중인 상품 조회
     */
    public Page<ItemResponseDto> findDiscountedItems(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        LocalDateTime now = LocalDateTime.now();
        return itemRepository.findDiscountedItems(now, pageable)
                .map(ItemResponseDto::new);
    }

    /**
     * 최신순 상품 조회
     */
    public Page<ItemResponseDto> findItemsOrderByCreatedDateDesc(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdDate"));
        return itemRepository.findAll(pageable)
                .map(ItemResponseDto::new);
    }



    /**
     *  상품 찾기
     */
    public Item findOne(Long itemId) {
        return itemRepository.findById(itemId)
                .orElseThrow(()->new IllegalArgumentException("해당 상품이 존재하지 않습니다. id=" + itemId));
    }

    /**
     *  상품 상세
     */
    public ItemResponseDto findItemDtoById(Long itemId) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("해당 상품이 존재하지 않습니다. id=" + itemId));

        return new ItemResponseDto(item);
    }


    /**
     *  상품 수정
     */
    @Transactional
    public void updateItem(Long itemId, ItemRequestDto itemRequestDto) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("해당 상품이 존재하지 않습니다. id=" + itemId));
        item.updateItem(itemRequestDto.getName(), itemRequestDto.getPrice(), itemRequestDto.getStockQuantity());
    }

    /**
     * 상품 삭제
     */
    @Transactional
    public void deleteItem(Long itemId) {
        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("해당 상품이 존재하지 않습니다. id=" + itemId));
        itemRepository.delete(item);
    }


    /**
     *  카테고리별 상품 조회 (대분류 상품 리스트 포함 조회 가능)
     */
    public List<ItemResponseDto> findItemsByCategory(Long categoryId) {
        // 카테고리 존재 확인
        if (!categoryRepository.existsById(categoryId)) {
            throw new IllegalArgumentException("카테고리를 찾을 수 없습니다.");
        }

        // 현재 카테고리 + 하위 카테고리 ID 조회
        List<Long> categoryIds = categoryRepository.findCategoryIdsIncludingChildren(categoryId);

        // ItemCategory 중간 테이블을 거쳐 상품 조회
        return itemRepository.findByCategoryIds(categoryIds).stream()
                .map(ItemResponseDto::new)
                .collect(Collectors.toList());
    }

/*    카테고리별 상품 조회 (before)
    public List<ItemResponseDto> findItemsByCategory(Long categoryId) {
        List<ItemCategory> links = itemCategoryRepository.findByCategory_Id(categoryId);
        return links.stream()
                .map(ic -> new ItemResponseDto(ic.getItem()))
                .collect(Collectors.toList());
    }*/


    /**
     * 초기 상품 생성
     */
    @Transactional
    public void initItem() {
        Category shortTShirt = categoryRepository.findByName("반팔").orElseThrow();
        Category longTShirt = categoryRepository.findByName("긴팔").orElseThrow();
        Category jeans = categoryRepository.findByName("청바지").orElseThrow();
        Category shortPants = categoryRepository.findByName("반바지").orElseThrow();
        Category sneakers = categoryRepository.findByName("운동화").orElseThrow();
        Category sandle = categoryRepository.findByName("샌들").orElseThrow();

        //반팔 티셔츠 (할인O)
        Item nikeShirt = new Item("나이키 반팔", "NIKE", 30000, 50, "나이키 반팔 티셔츠 입니다.");
        nikeShirt.setImageUrl("/images/nike-shirt.jpg");
        nikeShirt.addCategory(shortTShirt);
        itemRepository.save(nikeShirt);

        Discount discount1 = Discount.create(nikeShirt, 20, LocalDateTime.now().minusDays(1),
                LocalDateTime.now().plusDays(7));
        nikeShirt.setDiscount(discount1);
        discountRepository.save(discount1);

        //긴팔 티셔츠 (할인X)
        Item adidasShirt = new Item("아디다스 긴팔", "ADIDAS", 20000, 20, "아디다스 긴팔 티셔츠 입니다.");
        adidasShirt.setImageUrl("/images/adidas-shirt.jpg");
        adidasShirt.addCategory(longTShirt);
        itemRepository.save(adidasShirt);

        //청바지 (할인X)
        Item levis = new Item("리바이스 청바지", "LEVIS",120000, 10, "리바이스 청바지 입니다.");
        levis.setImageUrl("/images/levis-jeans.jpg");
        levis.addCategory(jeans);
        itemRepository.save(levis);

        //반바지 (할인X)
        Item nikeShort = new Item("나이키 쇼츠", "NIKE", 30000, 40, "나이키 쇼츠 입니다.");
        nikeShort.setImageUrl("/images/nike-short.jpg");
        nikeShort.addCategory(shortPants);
        itemRepository.save(nikeShort);


        //운동화 (할인O)
        Item newBalance = new Item("뉴발란스 993", "NEW BALANCE", 320000, 30, "뉴발란스 993 입니다.");
        newBalance.setImageUrl("/images/newbalance993.jpg");
        newBalance.addCategory(sneakers);
        itemRepository.save(newBalance);

        Discount discount2 = Discount.create(newBalance, 10, LocalDateTime.now(),
                LocalDateTime.now().plusDays(7));
        newBalance.setDiscount(discount2);
        discountRepository.save(discount2);

        //샌들 (할인X)
        Item buk = new Item("버캔스탁 샌들", "BIRKENSTOCK",  45000, 100, "버캔스탁 샌들 입니다.");
        buk.setImageUrl("/images/buk.jpg");
        buk.addCategory(sandle);
        itemRepository.save(buk);

    }


}
