package toyproject.market.backend.admin.restcontroller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import toyproject.market.backend.admin.dto.item.ItemRegisterResponseDto;
import toyproject.market.backend.dto.item.ItemRequestDto;
import toyproject.market.backend.dto.item.ItemResponseDto;
import toyproject.market.backend.dto.page.PageResponse;
import toyproject.market.backend.service.ItemService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/items")
public class AdminItemController {

    private final ItemService itemService;

    /**
     * 모든 상품 조회
     */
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
     * 상품 등록
     */
/*    @PostMapping
    public ResponseEntity<ItemRegisterResponseDto> registerItem(@RequestBody ItemRegisterRequestDto request) {
        Long itemId = itemService.saveItem(request.getItemRequestDto(), request.getCategoryIds());
        ItemRegisterResponseDto response = new ItemRegisterResponseDto(itemId, request.getItemRequestDto().getName(), "상품 등록 성공");
        return ResponseEntity.ok(response);
    }*/

    /**
     * 상품 등록 (이미지 추가)
     */
    @Operation(summary = "admin에서 상품 등록(이미지 추가)", description = "admin에서 상품 등록(이미지 추가) 입니다.")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ItemRegisterResponseDto> registerItemImage(
            @RequestPart("item") ItemRequestDto itemRequestDto,
            @RequestPart("categoryIds") List<Long> categoryIds,
            @RequestPart("image") MultipartFile imageFile) {

        String imageUrl = itemService.saveImage(imageFile);
        Long itemId = itemService.saveItems(itemRequestDto, categoryIds, imageUrl);

        return ResponseEntity.ok(
                new ItemRegisterResponseDto(itemId, itemRequestDto.getName(), "이미지 포함 상품 등록 완료")
        );

    }

    /**
     *  상품 수정
     */
    @PutMapping("/{id}")
    public ResponseEntity<Long> updateItem(@PathVariable("id") Long id, @RequestBody ItemRequestDto itemRequestDto) {
        itemService.updateItem(id, itemRequestDto);
        return ResponseEntity.ok(id);
    }

    /**
     *  상품 삭제
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable("id") Long id) {
        itemService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }


}
