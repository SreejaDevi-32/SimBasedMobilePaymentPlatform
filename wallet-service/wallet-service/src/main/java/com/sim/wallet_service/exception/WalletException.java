package com.sim.wallet_service.exception;

public abstract class WalletException extends RuntimeException {

    protected WalletException(String message) {
        super(message);
    }
}
