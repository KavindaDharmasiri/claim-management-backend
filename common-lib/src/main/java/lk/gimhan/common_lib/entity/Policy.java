package lk.gimhan.common_lib.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@Entity
@Data
public class Policy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long policyId;

    @ManyToOne
    private User user;

    private String policyNumber;
    private String policyType;
    private String coverageType;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal premium;

    @ManyToOne
    private User createdBy;  // Admin

    private LocalDateTime createdAt = LocalDateTime.now();

}
