package com.sim.payment_service.dto;

public record PaymentInitiationResponse(
		
		String transactionRef,
		String clientSecret
		) {
}
