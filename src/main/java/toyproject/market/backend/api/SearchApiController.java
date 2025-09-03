package toyproject.market.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import toyproject.market.backend.dto.item.ItemResponseDto;
import toyproject.market.backend.dto.page.PageResponse;
import toyproject.market.backend.service.SearchService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class SearchApiController {

    private final SearchService searchService;

    @Operation(summary = "상품 검색", description = "상품 검색 입니다.")
    @GetMapping("/search")
    public ResponseEntity<PageResponse<ItemResponseDto>> searchItems(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<ItemResponseDto> items = searchService.searchItemsByKeyword(keyword, PageRequest.of(page, size));

        PageResponse<ItemResponseDto> response = PageResponse.of(items);
        return ResponseEntity.ok(response);
    }

}
