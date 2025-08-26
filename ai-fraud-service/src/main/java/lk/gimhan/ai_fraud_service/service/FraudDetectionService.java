package lk.gimhan.ai_fraud_service.service;

import lk.gimhan.common_lib.dto.ClaimDTO;
import lk.gimhan.common_lib.dto.fraud.FraudCheckRequest;
import org.springframework.stereotype.Service;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@Service
public class FraudDetectionService {

    public boolean isFraudulent(ClaimDTO claimDTO) {
        // Dummy logic: suspicious if amount > 10,000 or empty description
        return claimDTO.getClaimAmount() > 10000 ||
                claimDTO.getDescription() == null ||
                claimDTO.getDescription().trim().isEmpty();
    }

    public double calculateRisk(FraudCheckRequest request) {
        double risk = 0.1;
        String desc = request.getDescription().toLowerCase();

        if (desc.contains("fire") || desc.contains("stolen") || desc.contains("loss") || desc.contains("fraud")) {
            risk += 0.5;
        }

        if (request.getClaimAmount() > 100000) {
            risk += 0.3;
        }

        return Math.min(1.0, risk);
    }
}
