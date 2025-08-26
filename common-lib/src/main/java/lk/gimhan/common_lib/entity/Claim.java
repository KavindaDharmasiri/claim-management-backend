package lk.gimhan.common_lib.entity;

import jakarta.persistence.*;
import lk.gimhan.common_lib.Util.ClaimStatus;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@Entity
@Table(name = "claims")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private String status; // e.g., SUBMITTED, APPROVED, REJECTED

    private LocalDate submittedAt;

    @UpdateTimestamp
    private LocalDate updatedAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User claimant;

    private String tenant;

    @Column(columnDefinition = "JSON")
    private String documentUrls;

    @Column(name = "fraud_probability")
    private Double fraudProbability;

    @ManyToOne
    private Policy policy;
}
