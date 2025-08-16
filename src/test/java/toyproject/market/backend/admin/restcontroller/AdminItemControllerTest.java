package toyproject.market.backend.admin.restcontroller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import toyproject.market.backend.domain.Category;
import toyproject.market.backend.domain.Discount;
import toyproject.market.backend.domain.Item;
import toyproject.market.backend.dto.item.ItemRequestDto;
import toyproject.market.backend.repository.CategoryRepository;
import toyproject.market.backend.repository.DiscountRepository;
import toyproject.market.backend.repository.ItemRepository;
import toyproject.market.backend.service.ItemService;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
@Transactional
class AdminItemControllerTest {

    @Autowired
    private ItemService itemService;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private DiscountRepository discountRepository;

    @Test
    void 이미지포함_상품등록_성공_할인X() {
        //given
        Category category = new Category("상의");
        categoryRepository.save(category);
        ItemRequestDto itemRequestDto = new ItemRequestDto();
        itemRequestDto.setName("테스트 반팔티");
        itemRequestDto.setPrice(15000);
        itemRequestDto.setStockQuantity(50);
        itemRequestDto.setExplains("테스트 반팔티 입니다.");
        String imageUrl = "";

        //when
        Long itemId = itemService.saveItems(itemRequestDto, List.of(category.getId()), imageUrl);
        System.out.println(itemId);

        //then
        Item savedItem = itemRepository.findById(itemId).orElseThrow(() -> new IllegalArgumentException("상품이 저장되지 않음"));
        assertThat(savedItem.getName()).isEqualTo("테스트 반팔티");
        assertThat(savedItem.getImageUrl()).isEqualTo(imageUrl);
        assertThat(savedItem.getItemCategories()).hasSize(1);
        assertThat(savedItem.getDiscount()).isNull();
    }

    @Test
    void 이미지포함_상품등록_성공_할인O() {
        // given
        Category category = new Category("하의");
        categoryRepository.save(category);

        LocalDateTime start = LocalDateTime.now();
        LocalDateTime end = start.plusDays(5);

        ItemRequestDto dto = new ItemRequestDto();
        dto.setName("테스트 반바지");
        dto.setPrice(25000);
        dto.setStockQuantity(30);
        dto.setExplains("편안한 여름용 반바지입니다.");
        dto.setDiscountRate(20);
        dto.setStartDate(start);
        dto.setEndDate(end);

        String imageUrl = "";

        // when
        Long itemId = itemService.saveItems(dto, List.of(category.getId()), imageUrl);

        // then
        Item savedItem = itemRepository.findById(itemId).orElseThrow(()->new IllegalArgumentException("상품등록안됨"));
        Discount discount = savedItem.getDiscount();

        assertThat(savedItem.getName()).isEqualTo("테스트 반바지");
        assertThat(discount).isNotNull();
        assertThat(discount.getDiscountRate()).isEqualTo(20);
        assertThat(discount.getStartDate()).isEqualTo(start);
        assertThat(discount.getEndDate()).isEqualTo(end);
    }


}