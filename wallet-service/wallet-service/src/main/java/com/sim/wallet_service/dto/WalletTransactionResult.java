package com.sim.wallet_service.dto;

import java.math.BigDecimal;

import com.sim.wallet_service.systemconstants.WalletTransactionType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class WalletTransactionResult {
    private Long userId;
    private String transactionRef;
    private WalletTransactionType type;
    private BigDecimal amount;
    private BigDecimal balance;
    private String message;
}

