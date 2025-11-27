package toyproject.market.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import toyproject.market.backend.dto.category.CategoryResponseDto;
import toyproject.market.backend.dto.category.CategoryWithItemsDto;
import toyproject.market.backend.service.CategoryService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/categories")
public class CategoryApiController {

    private final CategoryService categoryService;

    @Operation(summary = "모든 카테고리 조회", description = "모든 카테고리 조회 입니다.")
    @GetMapping
    public ResponseEntity<List<CategoryWithItemsDto>> getCategories() {
        List<CategoryWithItemsDto> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    @Operation(summary = "특정 카테고리와 모든 상위 카테고리 상품 조회", description = "특정 카테고리와 모든 상위 카테고리 상품 조회 입니다. 1.상의 2.하의 3.신발 4.반팔 5.긴팔 6.청바지 7.반바지 8.운동화 9.샌들")
    @GetMapping("/{code}/items")
    public ResponseEntity<CategoryWithItemsDto> getItemsByCategoryCode(@PathVariable("code") String code) {
        CategoryWithItemsDto category = categoryService.getCategoryWithItemsByCode(code);
        return ResponseEntity.ok(category);
    }

    @Operation(summary = "카테고리만 조회", description = "카테고리만 조회 입니다.")
    @GetMapping("/only")
    public ResponseEntity<List<CategoryResponseDto>> getOnlyCategories() {
        List<CategoryResponseDto> categories = categoryService.findCategoryDtos();
        return ResponseEntity.ok(categories);
    }



}
