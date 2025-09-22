package main.java.com.lowLevelDesign.LLD_PaymentWallet.Entity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class Wallet {
    private UUID walletId;
    private UUID userId;
    private BigDecimal balance;
    private String currency;
//    private long version; // For optimistic locking
    private Instant createdAt;
    private Instant updatedAt;

//    public Wallet()
}
