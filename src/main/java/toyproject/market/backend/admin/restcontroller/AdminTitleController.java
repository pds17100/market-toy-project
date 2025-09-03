package toyproject.market.backend.admin.restcontroller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import toyproject.market.backend.admin.dto.item.ItemRegisterResponseDto;
import toyproject.market.backend.admin.dto.title.TitleRequestDto;
import toyproject.market.backend.admin.dto.title.TitleResponseDto;
import toyproject.market.backend.service.TitleService;

import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/title")
public class AdminTitleController {

    private final TitleService titleService;

    @Operation(summary = "슬라이드 사진 등록", description = "슬라이드 사진 등록 입니다.")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<TitleResponseDto> registerTitleImage(
            @RequestPart("title") TitleRequestDto titleRequestDto,
            @RequestPart("image") MultipartFile imageFile) {

        String imageUrl = titleService.saveImage(imageFile);
        Long titleId = titleService.saveTitle(titleRequestDto, imageUrl);
        TitleResponseDto titleResponseDto = new TitleResponseDto(titleId, imageUrl, titleRequestDto.getText());

        return ResponseEntity.ok(titleResponseDto);
    }

    @Operation(summary = "슬라이드 사진 가져오기", description = "슬라이드 사진 가져오기 입니다.")
    @GetMapping
    public ResponseEntity<List<TitleResponseDto>> getTitleImages() {
        List<TitleResponseDto> titles = titleService.findAllTitleDtos();
        return ResponseEntity.ok(titles);
    }

}
