package lk.gimhan.claim_service.controller;

import lk.gimhan.claim_service.config.MultipartInputStreamFileResource;
import lk.gimhan.claim_service.service.ClaimService;
import lk.gimhan.common_lib.dto.ClaimDTO;
import lk.gimhan.common_lib.dto.fraud.ClaimFraudResponseDTO;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 ALL RIGHT RESERVED By kavinda_d
 @AUTHOR : kavinda_d
 @PROJECT : Insurance Claim Management   
 */

@RestController
@RequestMapping("/claims")
public class ClaimController {
    private final ClaimService claimService;

    private final RestTemplate restTemplate;

    public ClaimController(ClaimService claimService, RestTemplate restTemplate) {
        this.claimService = claimService;
        this.restTemplate = restTemplate;
    }

//    @PostMapping
//    public ResponseEntity<?> submitClaim(@RequestBody ClaimDTO dto) {
//        return ResponseEntity.ok(claimService.submitClaim(dto, id));
//    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getClaim(@PathVariable Long id) {
        return ResponseEntity.ok(claimService.getClaim(id));
    }

    @PostMapping("/{id}/{status}")
    public ResponseEntity<?> updateClaim(@PathVariable Long id,@PathVariable String status) {
        return ResponseEntity.ok(claimService.updateClaim(id,status));
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllClaim() {
        return ResponseEntity.ok(claimService.getClaims());
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ClaimDTO> submitClaim(
            @RequestParam("title") String title,
            @RequestParam("user") int userId,
            @RequestParam("policyId") int policyId,
            @RequestParam("description") String description,
            @RequestParam("documents") List<MultipartFile> documents) {

        if (documents == null || documents.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        try {
            List<String> documentUrls = new ArrayList<>();

            // Upload all files
            for (MultipartFile file : documents) {
                if (file.isEmpty()) continue;
                String uploadedUrl = uploadFileToDocumentService(file);
                documentUrls.add(uploadedUrl);
            }

            if (documentUrls.isEmpty()) {
                return ResponseEntity.badRequest().body(null);
            }

            ClaimDTO dto = new ClaimDTO();
            dto.setTitle(title);
            dto.setDescription(description);
            dto.setStatus("PENDING");
            dto.setSubmittedDate(LocalDate.now());
            dto.setDocumentUrls(documentUrls); // ✅ Now stores ALL URLs
            dto.setUserId((long) userId);
            dto.setPolicyId((long) policyId);

            ClaimDTO savedDto = claimService.submitClaim(dto);
            return ResponseEntity.ok(savedDto);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(null);
        }
    }


    private String uploadFileToDocumentService(MultipartFile file) throws IOException {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", new MultipartInputStreamFileResource(file.getInputStream(), file.getOriginalFilename()));

        HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(
                    "http://localhost:8085/documents/upload",
                    requestEntity,
                    String.class);

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return response.getBody().trim();
            } else {
                throw new RuntimeException("Document service rejected file: " + file.getOriginalFilename());
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to upload file: " + file.getOriginalFilename(), e);
        }
    }

    @PostMapping("/check-fraud")
    public ResponseEntity<ClaimFraudResponseDTO> checkClaimFraud(@RequestBody ClaimDTO dto) {
        ClaimFraudResponseDTO result = claimService.checkFraud(dto);
        return ResponseEntity.ok(result);
    }
}
