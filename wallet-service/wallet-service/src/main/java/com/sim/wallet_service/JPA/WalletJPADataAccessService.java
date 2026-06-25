package com.sim.wallet_service.JPA;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.sim.wallet_service.dao.WalletDao;
import com.sim.wallet_service.dto.WalletTransactionResult;
import com.sim.wallet_service.entity.Wallet;
import com.sim.wallet_service.entity.WalletLedger;
import com.sim.wallet_service.repository.WalletLedgerRepository;
import com.sim.wallet_service.repository.WalletRepository;
import com.sim.wallet_service.systemconstants.WalletTransactionType;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Repository("jpa")
@Slf4j
public class WalletJPADataAccessService implements WalletDao {

    private final WalletRepository walletRepo;
    private final WalletLedgerRepository ledgerRepo;

    public WalletJPADataAccessService(WalletRepository walletRepo,
                                      WalletLedgerRepository ledgerRepo) {
        this.walletRepo = walletRepo;
        this.ledgerRepo = ledgerRepo;
    }

    @Override
    @Transactional
    public WalletTransactionResult credit(Long userId,
                                          BigDecimal amount,
                                          String transactionRef) {

        log.info("Credit request received | userId={} amount={} ref={}",
                 userId, amount, transactionRef);

        if (ledgerRepo.existsByTransactionRef(transactionRef)) {
            log.warn("Duplicate credit transaction ignored | ref={}", transactionRef);

            Wallet wallet = walletRepo.findByUserId(userId)
                    .orElseThrow(() -> new IllegalStateException("Wallet not found"));

            return WalletTransactionResult.builder()
                    .userId(userId)
                    .transactionRef(transactionRef)
                    .type(WalletTransactionType.CREDIT)
                    .amount(amount)
                    .balance(wallet.getBalance())
                    .message("Duplicate transaction ignored")
                    .build();
        }

        Wallet wallet = walletRepo.findByUserId(userId)
                .orElseGet(() -> {
                    log.info("Creating new wallet for userId={}", userId);
                    return walletRepo.save(
                            Wallet.builder()
                                    .userId(userId)
                                    .balance(BigDecimal.ZERO)
                                    .build()
                    );
                });

        wallet.setBalance(wallet.getBalance().add(amount));
        walletRepo.save(wallet);

        ledgerRepo.save(
                WalletLedger.builder()
                        .userId(userId)
                        .transactionRef(transactionRef)
                        .amount(amount)
                        .type(WalletTransactionType.CREDIT)
                        .build()
        );

        log.info("Credit successful | userId={} newBalance={}",
                 userId, wallet.getBalance());

        return WalletTransactionResult.builder()
                .userId(userId)
                .transactionRef(transactionRef)
                .type(WalletTransactionType.CREDIT)
                .amount(amount)
                .balance(wallet.getBalance())
                .message("Credit successful")
                .build();
    }

    @Override
    @Transactional
    public WalletTransactionResult debit(Long userId,
                                         BigDecimal amount,
                                         String transactionRef) {

        log.info("Debit request received | userId={} amount={} ref={}",
                 userId, amount, transactionRef);

        if (ledgerRepo.existsByTransactionRef(transactionRef)) {
            log.warn("Duplicate debit transaction ignored | ref={}", transactionRef);

            Wallet wallet = walletRepo.findByUserId(userId)
                    .orElseThrow(() -> new IllegalStateException("Wallet not found"));

            return WalletTransactionResult.builder()
                    .userId(userId)
                    .transactionRef(transactionRef)
                    .type(WalletTransactionType.DEBIT)
                    .amount(amount)
                    .balance(wallet.getBalance())
                    .message("Duplicate transaction ignored")
                    .build();
        }

        Wallet wallet = walletRepo.findByUserId(userId)
                .orElseThrow(() -> {
                    log.error("Wallet not found for userId={}", userId);
                    return new IllegalStateException("Wallet not found");
                });

        if (wallet.getBalance().compareTo(amount) < 0) {
            log.error("Insufficient balance | userId={} balance={} amount={}",
                      userId, wallet.getBalance(), amount);
            throw new IllegalStateException("Insufficient balance");
        }

        wallet.setBalance(wallet.getBalance().subtract(amount));
        walletRepo.save(wallet);

        ledgerRepo.save(
                WalletLedger.builder()
                        .userId(userId)
                        .transactionRef(transactionRef)
                        .amount(amount)
                        .type(WalletTransactionType.DEBIT)
                        .build()
        );

        log.info("Debit successful | userId={} newBalance={}",
                 userId, wallet.getBalance());

        return WalletTransactionResult.builder()
                .userId(userId)
                .transactionRef(transactionRef)
                .type(WalletTransactionType.DEBIT)
                .amount(amount)
                .balance(wallet.getBalance())
                .message("Debit successful")
                .build();
    }

    @Override
    public BigDecimal getBalance(Long userId) {

        log.debug("Fetching wallet balance | userId={}", userId);

        return walletRepo.findByUserId(userId)
                .map(Wallet::getBalance)
                .orElse(BigDecimal.ZERO);
    }
}
