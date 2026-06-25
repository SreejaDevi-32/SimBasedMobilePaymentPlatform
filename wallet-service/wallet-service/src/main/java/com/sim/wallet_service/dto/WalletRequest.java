package com.sim.wallet_service.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class WalletRequest {
	
	private Long userId;
	private BigDecimal amount;
	private String transactionRef;

}
