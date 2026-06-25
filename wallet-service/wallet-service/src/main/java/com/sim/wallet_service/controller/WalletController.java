package com.sim.wallet_service.controller;

import java.math.BigDecimal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sim.wallet_service.dto.WalletRequest;
import com.sim.wallet_service.dto.WalletTransactionResult;
import com.sim.wallet_service.service.WalletService;

@RestController
@RequestMapping("/api/v1/wallet")
public class WalletController {
	
	private final WalletService walletService;

	public WalletController(WalletService walletService) {
		super();
		this.walletService = walletService;
	}
	
	@PostMapping("/credit")
	public ResponseEntity<Void> credit(@RequestBody WalletRequest walletRequest)
	{
		WalletTransactionResult walletResult = walletService.credit(
				walletRequest.getUserId(), 
				walletRequest.getAmount(),
				walletRequest.getTransactionRef());
		return ResponseEntity.ok().build();
	}
	
	@PostMapping("/debit")
	public ResponseEntity<Void> debit(@RequestBody WalletRequest walletRequest) 
	{
		walletService.debit(
				walletRequest.getUserId(), 
				walletRequest.getAmount(), 
				walletRequest.getTransactionRef()
				);
		return ResponseEntity.ok().build();
	}
	
	@GetMapping("/{userId}/balance")
	public ResponseEntity<BigDecimal> balance(@PathVariable Long userId)
	{
		return ResponseEntity.ok(walletService.getBalance(userId));
	}
	

}
