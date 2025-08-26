package lk.gimhan.common_lib.dto;

import lombok.*;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String username;
    private String password;
    private String email;
    private Long tenantId;
    private String role;

    public UserDTO(Long id, String username, String email, Long id1, String role) {
        this.email = email;
        this.id = id;
        this.username = username;
        this.tenantId = id1;
        this.role = role;
    }
}
