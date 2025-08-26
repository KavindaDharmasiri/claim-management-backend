package lk.gimhan.document_service.controller;

import lk.gimhan.document_service.TestDTO;
import lk.gimhan.document_service.service.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.UUID;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@RestController
@RequestMapping("/documents")
public class DocumentController {

//    @Value("${upload.dir:/uploads}")
    private String uploadDir = "C:\\Users\\kavinda_d\\Documents\\elmu campus\\Insurance Claim Management\\document-service\\src\\main\\java\\lk\\gimhan\\document_service\\uploads";

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        if (file.isEmpty()) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("File is empty");

        String fileName = UUID.randomUUID() + "_" + StringUtils.cleanPath(file.getOriginalFilename());
        Path path = Paths.get(uploadDir, fileName);
        Files.createDirectories(path.getParent());
        file.transferTo(path);

        return ResponseEntity.ok( fileName);
    }

    @PostMapping("/download")
    public ResponseEntity<byte[]> downloadFile(@RequestBody TestDTO test) throws IOException {
        System.out.println("hit");

        Path path = Paths.get(uploadDir, test.getName());
        if (!Files.exists(path)) return ResponseEntity.notFound().build();

        byte[] fileBytes = Files.readAllBytes(path);

        // Detect the content type (e.g. image/jpeg, application/pdf)
        String contentType = Files.probeContentType(path);
        if (contentType == null) {
            contentType = "application/octet-stream"; // default binary type
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType(contentType));
        headers.setContentDisposition(ContentDisposition
                .inline() // use .attachment() if you want forced download
                .filename(path.getFileName().toString())
                .build());

        return ResponseEntity.ok()
                .headers(headers)
                .body(fileBytes);
    }


    @GetMapping("/test")
    public ResponseEntity<String> downloadFileByName() {
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body("KG");
    }
}
