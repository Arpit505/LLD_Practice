package main.java.com.lowLevelDesign.LLD_PaymentWallet.Service;

import main.java.com.lowLevelDesign.LLD_PaymentWallet.Entity.Transaction;
import main.java.com.lowLevelDesign.LLD_PaymentWallet.Entity.TransactionType;
import main.java.com.lowLevelDesign.LLD_PaymentWallet.Repository.TransactionRepository;
import main.java.com.lowLevelDesign.LLD_PaymentWallet.Repository.WalletRepository;

import java.math.BigDecimal;
import java.util.UUID;

public class TransactionService {
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;

    public TransactionService(WalletRepository wr, TransactionRepository tr)
    {
        this.walletRepository = wr;
        this.transactionRepository = tr;
    }

    public Transaction createTransaction(UUID walletId, TransactionType type,
                                         BigDecimal amount, String counterparty,
                                         String idempotencyKey) {

        Transaction tx = new Transaction();

        try {
            transactionRepository.findByIdempotencyKey(idempotencyKey)
                    .ifPresent(tx1 -> {
                        throw new IllegalStateException("Duplicate request with same idempotency key");
                    });
             // set transaction attributes
            transactionRepository.save(tx);
        }
        catch(Exception e) {
            System.out.println("Invalid transaction " + e.getMessage());
        }
        finally {
            System.out.println("Transaction is created");
        }
        return tx;
    }

    public void markTransactionSuccess(UUID txId) {
        Transaction tx = transactionRepository.findById(txId)
                .orElseThrow(() -> new IllegalArgumentException("Transaction not found"));
//        tx.setStatus(TransactionStatus.SUCCESS);
//        tx.setUpdatedAt(java.time.Instant.now());
        transactionRepository.save(tx);
    }

    public void markTransactionFailed(UUID txId) {
        Transaction tx = transactionRepository.findById(txId)
                .orElseThrow(() -> new IllegalArgumentException("Transaction not found"));
//        tx.setStatus(TransactionStatus.FAILED);
//        tx.setUpdatedAt(java.time.Instant.now());
        transactionRepository.save(tx);
    }

}
