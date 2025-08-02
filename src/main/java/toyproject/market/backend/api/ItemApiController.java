package toyproject.market.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.dto.item.ItemResponseDto;
import toyproject.market.backend.dto.page.PageResponse;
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
/*    @GetMapping
    public ResponseEntity<Page<ItemResponseDto>> findItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<ItemResponseDto> items = itemService.findItemDtoByPage(PageRequest.of(page, size));
        return ResponseEntity.ok(items);
    }*/

    //페이징 + 불필요한 Page 필드 삭제
    @Operation(summary = "모든 상품 조회", description = "모든 상품 조회 입니다.")
    @GetMapping
    public ResponseEntity<PageResponse<ItemResponseDto>> findItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<ItemResponseDto> items = itemService.findItemDtoByPage(PageRequest.of(page, size));

        PageResponse<ItemResponseDto> response = PageResponse.of(items);
        return ResponseEntity.ok(response);
    }

    /**
     * 할인 중인 상품 조회
     */
    @Operation(summary = "할인 중인 상품 조회", description = "할인 중인 상품 조회 입니다.")
    @GetMapping("/discounted")
    public ResponseEntity<PageResponse<ItemResponseDto>> findDiscountedItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<ItemResponseDto> discountedItems = itemService.findDiscountedItems(page, size);
        PageResponse<ItemResponseDto> response = PageResponse.of(discountedItems);
        return ResponseEntity.ok(response);
    }

    /**
     * 최신순 상품 조회
     */
    @Operation(summary = "최신순 상품 조회", description = "최신순 상품 조회 입니다.")
    @GetMapping("/latest")
    public ResponseEntity<PageResponse<ItemResponseDto>> findLatestItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<ItemResponseDto> latestItems = itemService.findItemsOrderByCreatedDateDesc(page, size);
        PageResponse<ItemResponseDto> response = PageResponse.of(latestItems);
        return ResponseEntity.ok(response);
    }



    /**
     * 상품 상세 조회
     */
    @Operation(summary = "상품 상세 조회", description = "상품 상세 조회 입니다.")
    @GetMapping("/{itemId}")
    public ResponseEntity<ItemResponseDto> findItem(@PathVariable Long itemId) {
        ItemResponseDto item = itemService.findItemDtoById(itemId);
        return ResponseEntity.ok(item);
    }


}
