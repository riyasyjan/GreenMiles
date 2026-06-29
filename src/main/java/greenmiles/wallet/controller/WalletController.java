package greenmiles.wallet.controller;

import greenmiles.dto.WalletResponse;
import greenmiles.wallet.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wallet")
public class WalletController {

    @Autowired
    private WalletService walletService;

    @GetMapping("/{userId}")
    public WalletResponse getWallet(@PathVariable Long userId) {

        return walletService.getWallet(userId);

    }
}