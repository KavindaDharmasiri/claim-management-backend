package lk.gimhan.blockchain_service.service;

import lk.gimhan.common_lib.dto.ClaimDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 ALL RIGHT RESERVED By kavinda_d
 @AUTHOR : kavinda_d
 @PROJECT : Insurance Claim Management   
 */

@Service
public class BlockchainLedgerService {
    private final List<String> ledger = new CopyOnWriteArrayList<>();

    public void addToLedger(String action, ClaimDTO claim) {
        Long claimId = claim.getClaimId(); // Make sure this is not null
        String newBlock = String.format("[%s] %s -> %s", LocalDateTime.now(), action, claim);

        // Find index of existing block for the same claimId
        int indexToUpdate = -1;
        for (int i = 0; i < ledger.size(); i++) {
            if (ledger.get(i).contains("claimId=" + claimId)) {
                indexToUpdate = i;
                break;
            }
        }

        if (indexToUpdate != -1) {
            // Update existing block
            ledger.set(indexToUpdate, newBlock);
        } else {
            // Add new block
            ledger.add(newBlock);
        }
    }


    public List<String> getLedger() {
        return Collections.unmodifiableList(ledger);
    }
}
