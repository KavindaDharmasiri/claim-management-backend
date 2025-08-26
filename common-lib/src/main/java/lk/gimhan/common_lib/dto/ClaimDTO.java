package lk.gimhan.common_lib.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClaimDTO {
    private Long claimId;
    private String policyNumber;
    private Long userId;
    private String userName;
    private Long policyId;
    private String tenantId;
    private String description;
    private List<String> documentUrls;
    private double claimAmount;
    private String status;
    private String title;
    private LocalDate submittedDate;
    private MultipartFile documents;
    private Double fraudProbability;

}
