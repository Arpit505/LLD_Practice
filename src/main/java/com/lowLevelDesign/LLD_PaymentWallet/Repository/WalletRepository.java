package main.java.com.lowLevelDesign.LLD_PaymentWallet.Repository;

import main.java.com.lowLevelDesign.LLD_PaymentWallet.Entity.Wallet;

import java.util.Optional;
import java.util.UUID;

public interface WalletRepository {
    Optional<Wallet> findById(UUID walletId);
    Optional<Wallet> findByUserId(UUID userId);

    // Lock row for update to prevent race conditions
    Optional<Wallet> getWalletForUpdate(UUID walletId);

    void save(Wallet wallet);
}
