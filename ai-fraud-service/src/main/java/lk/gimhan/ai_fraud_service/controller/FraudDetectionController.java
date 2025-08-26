package lk.gimhan.ai_fraud_service.controller;

import lk.gimhan.ai_fraud_service.service.FraudDetectionService;
import lk.gimhan.common_lib.dto.ClaimDTO;
import lk.gimhan.common_lib.dto.fraud.FraudCheckRequest;
import lk.gimhan.common_lib.dto.fraud.FraudCheckResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@RestController
@RequestMapping("/fraud")
public class FraudDetectionController {

    private final FraudDetectionService fraudDetectionService;

    public FraudDetectionController(FraudDetectionService fraudDetectionService) {
        this.fraudDetectionService = fraudDetectionService;
    }

    @PostMapping("/detect")
    public ResponseEntity<Boolean> detectFraud(@RequestBody ClaimDTO claimDTO) {
        boolean isFraudulent = fraudDetectionService.isFraudulent(claimDTO);
        return ResponseEntity.ok(isFraudulent);
    }

    @PostMapping
    public FraudCheckResponseDTO checkFraud(@RequestBody FraudCheckRequest request) {
        double risk = fraudDetectionService.calculateRisk(request);
        return new FraudCheckResponseDTO(risk);
    }

}
