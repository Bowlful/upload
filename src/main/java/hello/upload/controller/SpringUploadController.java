package hello.upload.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@Controller
@RequestMapping("/spring")
public class SpringUploadController {

    @Value("${file.dir}")
    private String fileDir;


    @GetMapping("/upload")
    public String newFile() {
        return "upload-from";
    }

    @PostMapping("/upload")
    public String saveFile(@RequestParam String fileName, @RequestParam MultipartFile file, HttpServletRequest request) throws IOException {

        log.info("request: {}", request);
        log.info("fileName: {}", fileName);
        log.info("multipartFile: {}", file);

        if (!file.isEmpty()) {
            // 파일 업로드시 이름 그대로 업로드시 경로조작으로 인한 위험이 있음
            // 따라서 파일 이름을 랜덤한 값으로 변경하여 저장
            String safeFileName = UUID.randomUUID().toString();
            String fullPath = fileDir + safeFileName;
            log.info("파일 저장 fullPath: {}", fullPath);
            file.transferTo(new File(fullPath));
        }

        return "upload-from";
    }

}
