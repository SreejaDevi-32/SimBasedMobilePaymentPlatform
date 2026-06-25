package com.sim.wallet_service.exception;

public class DuplicateTransactionException extends WalletException {
    public DuplicateTransactionException(String transactionRef) {
        super("Duplicate transaction detected: " + transactionRef);
    }
}
