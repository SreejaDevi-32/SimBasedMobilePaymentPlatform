package com.sim.wallet_service.exception;

import java.math.BigDecimal;

public class InsufficientBalanceException extends WalletException {
    public InsufficientBalanceException(Long userId, 
                                        BigDecimal balance,
                                        BigDecimal amount) {
        super(String.format(
                "Insufficient balance for userId=%d | balance=%s | amount=%s",
                userId, balance, amount
        ));
    }
}
