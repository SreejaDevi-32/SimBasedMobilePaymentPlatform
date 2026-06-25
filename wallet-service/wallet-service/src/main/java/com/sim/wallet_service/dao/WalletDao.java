package com.sim.wallet_service.dao;

import java.math.BigDecimal;

import com.sim.wallet_service.dto.WalletTransactionResult;

public interface WalletDao {
	public WalletTransactionResult credit(Long userId,BigDecimal amount,String transactionRef);
	public WalletTransactionResult debit(Long userId,BigDecimal amount,String transactionRef);
	public BigDecimal getBalance(Long userId);
}
