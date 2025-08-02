package toyproject.market.backend.api;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import toyproject.market.backend.dto.item.ItemResponseDto;
import toyproject.market.backend.dto.main.MainPageResponseDto;
import toyproject.market.backend.dto.page.PageResponse;
import toyproject.market.backend.service.ItemService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class HomeApiController {

    private final ItemService itemService;

    @GetMapping("/home")
    public ResponseEntity<PageResponse<ItemResponseDto>> findItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<ItemResponseDto> items = itemService.findItemDtoByPage(PageRequest.of(page, size));

        PageResponse<ItemResponseDto> response = PageResponse.of(items);
        return ResponseEntity.ok(response);
    }

    //검색 기능
/*    @GetMapping("/search")
    public ResponseEntity<PageResponse<ItemResponseDto>> searchItems(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<ItemResponseDto> items = itemService.searchItems(keyword, page, size);
        PageResponse<ItemResponseDto> response = PageResponse.of(items);
        return ResponseEntity.ok(response);
    }*/

    //메인 페이지 전용 API
/*    @GetMapping("/main")
    public ResponseEntity<MainPageResponseDto> getMainPageData() {
        MainPageResponseDto mainPageData = itemService.getMainPageData();
        return ResponseEntity.ok(mainPageData);
    }*/

}
