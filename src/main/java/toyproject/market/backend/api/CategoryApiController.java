package toyproject.market.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import toyproject.market.backend.domain.Category;
import toyproject.market.backend.dto.category.CategoryItemsResponseDto;
import toyproject.market.backend.dto.category.CategoryResponseDto;
import toyproject.market.backend.dto.item.ItemResponseDto;
import toyproject.market.backend.repository.CategoryRepository;
import toyproject.market.backend.service.CategoryService;
import toyproject.market.backend.service.ItemService;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class CategoryApiController {

    private final CategoryService categoryService;
    private final CategoryRepository categoryRepository;
    private final ItemService itemService;

    /**
     * 카테고리별 상품 조회
     */
    @Operation(summary = "카테고리별 상품 조회", description = "카테고리별 상품 조회 입니다. 1.상의 2.하의 3.신발 4.반팔 5.긴팔 6.청바지 7.반바지 8.운동화 9.샌들")
    @GetMapping("/categories/{categoryId}")
    public ResponseEntity<CategoryItemsResponseDto> getItemsByCategory(@PathVariable("categoryId") Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 카테고리 입니다."));

        CategoryResponseDto categoryResponseDto = new CategoryResponseDto(
                category.getId(),
                category.getName(),
                category.getParent() != null ? category.getParent().getId() : null);

        List<ItemResponseDto> items = itemService.findItemsByCategory(categoryId);

        CategoryItemsResponseDto response = new CategoryItemsResponseDto(categoryResponseDto, items);
        return ResponseEntity.ok(response);

    }

/*    @Operation(summary = "카테고리별 상품 조회", description = "카테고리별 상품 조회 입니다. 1.상의 2.하의 3.신발 4.반팔 5.긴팔 6.청바지 7.반바지 8.운동화 9.샌들")
    @GetMapping("/categories/{categoryId}")
    public ResponseEntity<List<ItemResponseDto>> getItemsByCategory(@PathVariable("categoryId") Long categoryId) {
        List<ItemResponseDto> items = itemService.findItemsByCategory(categoryId);
        return ResponseEntity.ok(items);
    }*/

    @Operation(summary = "카테고리 조회", description = "카테고리 조회 입니다.")
    @GetMapping("/categories")
    public ResponseEntity<List<CategoryResponseDto>> getCategories() {
        List<CategoryResponseDto> categoryDtos = categoryService.findCategoryDtos();
        return ResponseEntity.ok(categoryDtos);
    }

}
