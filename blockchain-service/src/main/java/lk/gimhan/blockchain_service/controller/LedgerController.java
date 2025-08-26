package lk.gimhan.blockchain_service.controller;

import lk.gimhan.blockchain_service.service.BlockchainLedgerService;
import lk.gimhan.common_lib.dto.ClaimDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * ALL RIGHT RESERVED By kavinda_d
 *
 * @AUTHOR : kavinda_d
 * @PROJECT : Insurance Claim Management
 */

@RestController
@RequestMapping("/ledger")
public class LedgerController {
    private final BlockchainLedgerService ledgerService;

    public LedgerController(BlockchainLedgerService ledgerService) {
        this.ledgerService = ledgerService;
    }

    @PostMapping
    public ResponseEntity<String> addToLedger(@RequestBody ClaimDTO claim) {
        // You can pass "Submitted" or any custom action from claim-service
        ledgerService.addToLedger("Submitted", claim);
        return ResponseEntity.ok("Added to ledger");
    }

    @GetMapping
    public List<String> getLedger() {
        return ledgerService.getLedger();
    }
}
