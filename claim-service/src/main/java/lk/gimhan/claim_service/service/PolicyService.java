package lk.gimhan.claim_service.service;

import lk.gimhan.claim_service.repository.PolicyRepository;
import lk.gimhan.common_lib.dto.policy.PolicyDTO;
import lk.gimhan.common_lib.entity.Policy;
import lk.gimhan.common_lib.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@Service
public class PolicyService {

    private final PolicyRepository policyRepository;
    private final RestTemplate restTemplate;

    public PolicyService(PolicyRepository policyRepository, RestTemplate restTemplate) {
        this.policyRepository = policyRepository;
        this.restTemplate = restTemplate;
    }

    public ResponseEntity<?> createPolicy(PolicyDTO dto) {

        User user = restTemplate.getForObject("http://localhost:8081/auth/user/" + dto.getUserId(), User.class);
        User admin = restTemplate.getForObject("http://localhost:8081/auth/user/" + dto.getCreatedById(), User.class);
//        User user = userRepository.findById(dto.getUserId()).orElseThrow();
//        User admin = userRepository.findById(dto.getCreatedById()).orElseThrow();

        Policy policy = new Policy();
        policy.setUser(user);
        policy.setCreatedBy(admin);
        policy.setPolicyNumber(dto.getPolicyNumber());
        policy.setPolicyType(dto.getPolicyType());
        policy.setCoverageType(dto.getCoverageType());
        policy.setStartDate(dto.getStartDate());
        policy.setEndDate(dto.getEndDate());
        policy.setPremium(dto.getPremium());

        return ResponseEntity.ok(policyRepository.save(policy));
    }

    public List<Policy> getPoliciesByUserId(Long userId) {
        return policyRepository.findByUserId(userId);
    }
}
