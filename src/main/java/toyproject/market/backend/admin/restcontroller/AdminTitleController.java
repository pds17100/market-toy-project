package toyproject.market.backend.admin.restcontroller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import toyproject.market.backend.admin.dto.item.ItemRegisterResponseDto;
import toyproject.market.backend.admin.dto.title.TitleRequestDto;
import toyproject.market.backend.admin.dto.title.TitleResponseDto;
import toyproject.market.backend.service.TitleService;


@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/title")
public class AdminTitleController {

    private final TitleService titleService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<TitleResponseDto> registerTitleImage(
            @RequestPart("title") TitleRequestDto titleRequestDto,
            @RequestPart("image") MultipartFile imageFile) {

        String imageUrl = titleService.saveImage(imageFile);
        Long titleId = titleService.saveTitle(titleRequestDto, imageUrl);
        TitleResponseDto titleResponseDto = new TitleResponseDto(titleId, imageUrl, titleRequestDto.getText());

        return ResponseEntity.ok(titleResponseDto);
    }

}
