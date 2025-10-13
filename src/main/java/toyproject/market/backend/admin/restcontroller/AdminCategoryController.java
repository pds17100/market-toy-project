package toyproject.market.backend.admin.restcontroller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import toyproject.market.backend.dto.category.CategoryRequestDto;
import toyproject.market.backend.dto.category.CategoryResponseDto;
import toyproject.market.backend.dto.item.ItemResponseDto;
import toyproject.market.backend.service.CategoryService;
import toyproject.market.backend.service.ItemService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminCategoryController {

    private final CategoryService categoryService;
    private final ItemService itemService;

    /**
     *  카테고리 생성
     */
    @Operation(summary = "카테고리 생성", description = "카테고리 생성 입니다.")
    @PostMapping("/categories")
    public ResponseEntity<CategoryResponseDto> createCategory(@RequestBody CategoryRequestDto request) {
        CategoryResponseDto response = categoryService.createCategory(request);

        return ResponseEntity.ok(response);
    }

/*    @Operation(summary = "카테고리 생성", description = "카테고리 생성 입니다.")
    @PostMapping("/categories")
    public ResponseEntity<Long> createCategory(@RequestBody CategoryRequestDto request) {
        Long categoryId = categoryService.createCategory(request);
        return ResponseEntity.ok(categoryId);
    }*/


    /**
     * 카테고리별 상품 조회
     */
    @Operation(summary = "카테고리별 상품 조회", description = "카테고리별 상품 조회 입니다.")
    @GetMapping("/categories/{categoryId}")
    public ResponseEntity<List<ItemResponseDto>> getItemsByCategory(@PathVariable("categoryId") Long categoryId) {
        List<ItemResponseDto> items = itemService.findItemsByCategory(categoryId);
        return ResponseEntity.ok(items);
    }

}
