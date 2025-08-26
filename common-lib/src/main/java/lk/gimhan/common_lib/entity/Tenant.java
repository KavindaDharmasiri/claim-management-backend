package lk.gimhan.common_lib.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tenant {
    @Id
    private String id;

    private String name;
    private String address;
    private String contactEmail;
    private String phoneNumber;
}
