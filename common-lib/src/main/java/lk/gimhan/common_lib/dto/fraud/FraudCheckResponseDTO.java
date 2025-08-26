package lk.gimhan.common_lib.dto.fraud;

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
@AllArgsConstructor
@NoArgsConstructor
public class FraudCheckResponseDTO {
    private double fraudProbability;
}
