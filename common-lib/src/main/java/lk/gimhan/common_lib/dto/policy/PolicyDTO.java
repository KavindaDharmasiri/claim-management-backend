package lk.gimhan.common_lib.dto.policy;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@Data
public class PolicyDTO {
    private Long userId;
    private String policyNumber;
    private String policyType;
    private String coverageType;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal premium;
    private Long createdById;
}
