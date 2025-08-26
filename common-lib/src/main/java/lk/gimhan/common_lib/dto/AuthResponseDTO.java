package lk.gimhan.common_lib.dto;

import lombok.Data;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@Data
public class AuthResponseDTO {
    private String token;
    private String role;
    private String username;
    private Long userId;
}
