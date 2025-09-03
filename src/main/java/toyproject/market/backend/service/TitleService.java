package toyproject.market.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import toyproject.market.backend.admin.dto.title.TitleRequestDto;
import toyproject.market.backend.admin.dto.title.TitleResponseDto;
import toyproject.market.backend.domain.Title;
import toyproject.market.backend.dto.member.MemberResponseDto;
import toyproject.market.backend.repository.TitleRepository;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TitleService {

    private final TitleRepository titleRepository;


    @Transactional
    public Long saveTitle(TitleRequestDto titleRequestDto, String imageUrl) {
        Title title = new Title(titleRequestDto.getText());
        title.setImageUrl(imageUrl);
        titleRepository.save(title);
        return title.getId();
    }

    /**
     *  이미지 저장
     */
    public String saveImage(MultipartFile image) {
        if (image.isEmpty()) {
            throw new IllegalArgumentException("이미지 파일이 비어 있습니다.");
        }

        try {
            String originalFilename = image.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String storeFileName = UUID.randomUUID().toString() + extension;

            String uploadDir = System.getProperty("user.dir") + "/upload/title";
            File dir = new File(uploadDir);
            if(!dir.exists()) dir.mkdirs();
            File saveFile = new File(dir, storeFileName);
            image.transferTo(saveFile);

            // 저장된 파일 경로 반환
            return "/title/" + storeFileName; // 또는 저장 경로에 맞는 URL

        } catch (IOException e) {
            throw new RuntimeException("이미지 저장 실패", e);
        }
    }


    public List<TitleResponseDto> findAllTitleDtos() {
        List<Title> titles = titleRepository.findAll();
        List<TitleResponseDto> titleDtos = titles.stream()
                .map(TitleResponseDto::new)
                .collect(Collectors.toList());
        return titleDtos;
    }

}
