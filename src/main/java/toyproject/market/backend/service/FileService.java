package toyproject.market.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileService {

    private final String uploadDir = System.getProperty("user.dir") + "/uploads/images/";

    public String saveImage(MultipartFile file) throws IOException {
        //고유 파일 이름 생성
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path filePath = Paths.get(uploadDir + fileName);

        //디렉토리 없으면 생성
        Files.createDirectories(filePath.getParent());

        //파일 저장
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        //프론트에서 접근가능한 URL 반환
        return "/images/" + fileName;
    }

}
