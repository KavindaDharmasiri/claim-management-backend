package lk.gimhan.claim_service.repository;

import lk.gimhan.common_lib.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 ALL RIGHT RESERVED By kavinda_d
 @AUTHOR : kavinda_d
 @PROJECT : Insurance Claim Management   
 */

@Repository
public interface ClaimRepository extends JpaRepository<Claim,Long> {
}
