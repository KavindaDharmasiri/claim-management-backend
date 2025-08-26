package lk.gimhan.tenant_service.repository;

import lk.gimhan.common_lib.entity.Tenant;
import lk.gimhan.common_lib.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */
@Repository
public interface TenantRepository extends JpaRepository<Tenant, Long> {
}
