package com.sim.wallet_service.exception;

import java.math.BigDecimal;

public class InvalidAmountException extends WalletException {
    public InvalidAmountException(BigDecimal amount) {
        super("Invalid transaction amount: " + amount);
    }
}
