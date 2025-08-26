package lk.gimhan.claim_service.controller;

import lk.gimhan.claim_service.repository.PolicyRepository;
import lk.gimhan.claim_service.service.PolicyService;
import lk.gimhan.common_lib.dto.policy.PolicyDTO;
import lk.gimhan.common_lib.entity.Policy;
import lk.gimhan.common_lib.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@RestController
@RequestMapping("/api/policies")
public class PolicyController {
    @Autowired
    private PolicyService policyService;

    @PostMapping("/add")
    public ResponseEntity<?> createPolicy(@RequestBody PolicyDTO dto) {
        return policyService.createPolicy(dto);
    }

    @GetMapping("/user/{userId}")
    public List<Policy> getPoliciesForUser(@PathVariable Long userId) {
        return policyService.getPoliciesByUserId(userId);
    }
}
