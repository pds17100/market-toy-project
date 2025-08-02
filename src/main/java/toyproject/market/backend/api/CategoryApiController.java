package toyproject.market.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import toyproject.market.backend.dto.item.ItemResponseDto;
import toyproject.market.backend.service.CategoryService;
import toyproject.market.backend.service.ItemService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class CategoryApiController {

    private final CategoryService categoryService;
    private final ItemService itemService;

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
