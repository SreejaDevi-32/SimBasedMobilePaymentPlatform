package com.sim.wallet_service.exception;

public class WalletNotFoundException extends WalletException {
    public WalletNotFoundException(Long userId) {
        super("Wallet not found for userId=" + userId);
    }
}
