package lk.gimhan.claim_service.service;

import lk.gimhan.claim_service.repository.ClaimRepository;
import lk.gimhan.claim_service.repository.PolicyRepository;
import lk.gimhan.common_lib.dto.ClaimDTO;
import lk.gimhan.common_lib.dto.fraud.ClaimFraudResponseDTO;
import lk.gimhan.common_lib.dto.policy.PolicyDTO;
import lk.gimhan.common_lib.entity.Claim;
import lk.gimhan.common_lib.entity.Policy;
import lk.gimhan.common_lib.entity.User;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 ALL RIGHT RESERVED By kavinda_d
 @AUTHOR : kavinda_d
 @PROJECT : Insurance Claim Management   
 */

@Service
public class ClaimService {
    private final ClaimRepository repo;
    private final PolicyRepository policyRepository;
    private final RestTemplate restTemplate;

    public ClaimService(ClaimRepository repo, PolicyRepository policyRepository, RestTemplate restTemplate) {
        this.repo = repo;
        this.policyRepository = policyRepository;
        this.restTemplate = restTemplate;
    }

    @Transactional
    public ClaimDTO submitClaim(ClaimDTO dto) {
        try {
            Claim claim = new Claim();

            // Fetch user
            User user = restTemplate.getForObject(
                    "http://localhost:8081/auth/user/" + dto.getUserId(),
                    User.class);
            if (user == null) throw new RuntimeException("User not found");

            // Fetch policy
            Policy policy = policyRepository.findById((long) dto.getPolicyId())
                    .orElseThrow(() -> new RuntimeException("Policy not found"));

            // Map fields
            claim.setClaimant(user);
            dto.setUserName(user.getUsername());
            claim.setPolicy(policy);
            claim.setTitle(dto.getTitle());
            claim.setDescription(dto.getDescription());
            claim.setStatus("PENDING");
            claim.setSubmittedAt(LocalDate.now());

            // ✅ Store all URLs as JSON or comma-separated
            // Option 1: Comma-separated (if your DB column is VARCHAR)
            claim.setDocumentUrls(String.join(",", dto.getDocumentUrls()));

            // Option 2 (Better): Use JSON column (e.g., PostgreSQL JSONB or MySQL JSON)
            // ObjectMapper mapper = new ObjectMapper();
            // claim.setDocumentUrls(mapper.writeValueAsString(dto.getDocumentUrls()));

            // Fraud score
            double fraudScore = getFraudScore(dto);
            claim.setFraudProbability(fraudScore);

            // Save
            Claim saved = repo.save(claim);
            dto.setClaimId(saved.getId());
            dto.setPolicyNumber(policy.getPolicyNumber());

            // Notify ledger (async would be better)
            try {
                restTemplate.postForObject("http://localhost:8084/ledger", dto, String.class);
            } catch (Exception e) {
                // Log warning, don't fail claim
                System.err.println("Failed to notify ledger: " + e.getMessage());
            }

            return dto;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to submit claim", e);
        }
    }




    public ClaimDTO getClaim(Long id) {
        Optional<Claim> entity = repo.findById(id);
        return entity.map(this::mapToDTO).orElse(null);
    }

    private ClaimDTO mapToDTO(Claim entity) {
        ClaimDTO claimDTO = new ClaimDTO();
        claimDTO.setClaimId(entity.getId());
        claimDTO.setStatus(entity.getStatus());
        claimDTO.setSubmittedDate(entity.getSubmittedAt());
        claimDTO.setTitle(entity.getTitle());
        claimDTO.setDocumentUrls(entity.getDocumentUrls() != null ? List.of(entity.getDocumentUrls().split(",")) : List.of());
        claimDTO.setPolicyNumber(entity.getPolicy().getPolicyNumber());
        claimDTO.setTenantId(entity.getTenant());
        claimDTO.setDescription(entity.getDescription());
        claimDTO.setUserId(entity.getClaimant().getId());
        claimDTO.setUserName(entity.getClaimant().getUsername());
        claimDTO.setFraudProbability(entity.getFraudProbability());
        return claimDTO;
    }

    private Claim mapToEntity(ClaimDTO dto) {
        Claim claim = new Claim();
        User user = new User();
        user.setId(dto.getUserId());
        claim.setClaimant(user);
        claim.setId(dto.getClaimId());
        claim.setStatus(dto.getStatus());
        claim.setTenant(dto.getTenantId());
        claim.setTitle(dto.getPolicyNumber());
        claim.setDescription(dto.getDescription());
        claim.setSubmittedAt(dto.getSubmittedDate());
        return claim;
    }

    public List<ClaimDTO> getClaims() {
        List<Claim> entity = repo.findAll();
        List<ClaimDTO> list = entity.stream().map(this::mapToDTO).toList();

        return list;
    }

    public Claim updateClaim(Long id, String status) {
        Optional<Claim> byId = repo.findById(id);
        byId.get().setStatus(status);
        Claim saved = repo.save(byId.get());
        ClaimDTO dto = mapToDTO(saved);
        restTemplate.postForObject("http://localhost:8084/ledger", dto, String.class);
        return saved;
    }

    public ClaimFraudResponseDTO checkFraud(ClaimDTO dto) {
        String fraudServiceUrl = "http://localhost:8086/fraud-check";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<ClaimDTO> request = new HttpEntity<>(dto, headers);
        ResponseEntity<ClaimFraudResponseDTO> response = restTemplate.exchange(
                fraudServiceUrl,
                HttpMethod.POST,
                request,
                ClaimFraudResponseDTO.class
        );
        return response.getBody();
    }

    public double getFraudScore(ClaimDTO dto) {
        String url = "http://localhost:8086/fraud-check";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();
        body.put("description", dto.getDescription());
        body.put("claimAmount", dto.getClaimAmount());

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
        try {
            ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.POST, entity, Map.class);
            if (response.getStatusCode().is2xxSuccessful()) {
                Object prob = response.getBody().get("fraudProbability");
                return prob instanceof Number ? ((Number) prob).doubleValue() : 0.0;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return 0.0;
    }


}
