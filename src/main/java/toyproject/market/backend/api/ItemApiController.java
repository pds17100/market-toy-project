package toyproject.market.backend.api;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.dto.item.ItemResponseDto;
import toyproject.market.backend.service.ItemService;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/items")
public class ItemApiController {

    private final ItemService itemService;

    /**
     * 모든 상품 조회
     */
/*    @GetMapping
    public List<ItemResponseDto> findItems() {
        return itemService.findAllItemDtos();
    }*/

    //모든 상품 조회(페이징 시도)
    @GetMapping
    public ResponseEntity<Page<ItemResponseDto>> findItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<ItemResponseDto> items = itemService.findItemDtoByPage(PageRequest.of(page, size));
        return ResponseEntity.ok(items);
    }

    /**
     * 할인 중인 상품 조회
     */
    @GetMapping("/discounted")
    public ResponseEntity<Page<ItemResponseDto>> findDiscountedItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<ItemResponseDto> discountedItems = itemService.findDiscountedItems(page, size);
        return ResponseEntity.ok(discountedItems);
    }

    /**
     * 최신순 상품 조회
     */
    @GetMapping("/latest")
    public ResponseEntity<Page<ItemResponseDto>> findLatestItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<ItemResponseDto> latestItems = itemService.findItemsOrderByCreatedDateDesc(page, size);
        return ResponseEntity.ok(latestItems);
    }



    /**
     * 상품 상세 조회
     */
    @GetMapping("/{itemId}")
    public ResponseEntity<ItemResponseDto> findItem(@PathVariable Long itemId) {
        ItemResponseDto item = itemService.findItemDtoById(itemId);
        return ResponseEntity.ok(item);
    }


}
