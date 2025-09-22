package main.java.com.lowLevelDesign.LLD_PaymentWallet.Entity;


import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class Transaction {
    private UUID transactionId;
    private UUID walletId;
    private TransactionType type;
    private BigDecimal amount;
    private TransactionStatus status;
    private String counterparty; // vpa or walletId as string
    private String idempotencyKey;
    private Instant createdAt;
    private Instant updatedAt;
    private String metadata; // JSON

    // Getters, Setters, Constructors
//    public Transaction() {
//
//    }

    public void setWalletId(UUID walletId) {
        this.walletId = walletId;
    }

    public void
}
