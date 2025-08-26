package lk.gimhan.common_lib.dto.fraud;

import lombok.Data;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@Data
public class FraudCheckRequest {
    private String description;
    private double claimAmount;
}
