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
public class TenantDTO {
    private Long id;
    private String name;
    private String description;
}

