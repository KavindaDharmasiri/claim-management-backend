package lk.gimhan.common_lib.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClaimBlockchainEventDTO {
    private Long claimId;
    private String status;
    private String timestamp; // Optional if using server time
}
