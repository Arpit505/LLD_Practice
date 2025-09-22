package main.java.com.lowLevelDesign.LLD_PaymentWallet.Service;

import main.java.com.lowLevelDesign.LLD_PaymentWallet.Entity.Transaction;
import main.java.com.lowLevelDesign.LLD_PaymentWallet.Entity.TransactionType;
import main.java.com.lowLevelDesign.LLD_PaymentWallet.Entity.Wallet;
import main.java.com.lowLevelDesign.LLD_PaymentWallet.Repository.TransactionRepository;
import main.java.com.lowLevelDesign.LLD_PaymentWallet.Repository.WalletRepository;

import java.math.BigDecimal;
import java.util.UUID;

public class WalletService {
    private  final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final TransactionService transactionService;

    public WalletService(WalletRepository wr, TransactionRepository tr, TransactionService ts) {
        this.walletRepository = wr;
        this.transactionRepository = tr;
        this.transactionService = ts;
    }

    public Wallet getWallet(UUID userId) {
        return walletRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("Wallet not found"));
    }

    public Transaction addMoney(UUID userId, BigDecimal amount, String idempotencyKey) {
        Wallet wallet = walletRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("Wallet not found"));

        Transaction addMoneytx = transactionService.createTransaction(userId, TransactionType.CASH_IN, amount, null, idempotencyKey);

        walletRepository.save(wallet);
//        transactionService.markTransactionSuccess(addMoneytx.getTransactionId());
        return null;
    }
}
