package main.java.com.lowLevelDesign.LLD_PaymentWallet.Repository;

import main.java.com.lowLevelDesign.LLD_PaymentWallet.Entity.Transaction;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransactionRepository {
    Optional<Transaction> findById(UUID transactionId);
    Optional<Transaction> findByIdempotencyKey(String idempotencyKey);

    void save(Transaction transaction);
    List<Transaction> findByWalletId(UUID walletId, int limit, int offset);
}
