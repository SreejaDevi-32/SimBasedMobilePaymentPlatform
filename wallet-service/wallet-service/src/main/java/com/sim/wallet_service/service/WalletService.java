package com.sim.wallet_service.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.sim.wallet_service.dao.WalletDao;
import com.sim.wallet_service.dto.WalletTransactionResult;

@Service
public class WalletService {
	
	public final WalletDao walletDao;

	public WalletService(WalletDao walletDao) {
		super();
		this.walletDao = walletDao;
	}
	
	public WalletTransactionResult credit(Long userId,BigDecimal amount,String transactionRef) 
	{
		return walletDao.credit(userId, amount, transactionRef);
	}
	public WalletTransactionResult debit(Long userId,BigDecimal amount,String transactionRef)
	{
		return walletDao.debit(userId, amount, transactionRef);
	}
	public BigDecimal getBalance(Long userId)
	{
		return walletDao.getBalance(userId);
	}

}
