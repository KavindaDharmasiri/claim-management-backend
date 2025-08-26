package lk.gimhan.tenant_service.service;

import lk.gimhan.common_lib.dto.TenantDTO;
import lk.gimhan.common_lib.entity.Tenant;
import lk.gimhan.tenant_service.repository.TenantRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@Service
public class TenantService {

    private final TenantRepository tenantRepository;

    public TenantService(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    public Tenant createTenant(Tenant tenant) {
        return tenantRepository.save(tenant);
    }

    public List<Tenant> getAllTenants() {
        return tenantRepository.findAll();
    }

    public Optional<Tenant> getTenant(Long id) {
        return tenantRepository.findById(id);
    }

    public void deleteTenant(Long id) {
        tenantRepository.deleteById(id);
    }
}
