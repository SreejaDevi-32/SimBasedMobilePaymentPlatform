package com.sim.wallet_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sim.wallet_service.entity.WalletLedger;

public interface WalletLedgerRepository extends JpaRepository<WalletLedger, Long> {
    boolean existsByTransactionRef(String transactionRef);
}

