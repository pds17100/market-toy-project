package toyproject.market.backend.api;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import toyproject.market.backend.admin.dto.title.TitleResponseDto;
import toyproject.market.backend.service.TitleService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/title")
public class TitleApiController {

    private final TitleService titleService;

    @Operation(summary = "슬라이드 사진 가져오기", description = "슬라이드 사진 가져오기 입니다.")
    @GetMapping
    public ResponseEntity<List<TitleResponseDto>> getTitleImages() {
        List<TitleResponseDto> titles = titleService.findAllTitleDtos();
        return ResponseEntity.ok(titles);
    }


}
