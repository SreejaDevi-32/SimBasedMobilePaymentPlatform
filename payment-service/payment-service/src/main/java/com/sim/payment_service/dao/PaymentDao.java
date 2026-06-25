package com.sim.payment_service.dao;

import java.math.BigDecimal;

import com.sim.payment_service.dto.PaymentInitiationResponse;
import com.sim.payment_service.entity.PaymentTransaction;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;

public interface PaymentDao {
	
	PaymentInitiationResponse initiatePayment(Long userId, BigDecimal ampunt) throws StripeException; 
	
	public void handleSuccess(String txRef);
	
	public void handleFailure(String txRef, String reason);
	
	public PaymentTransaction getByRef(String txRef);
	
	

}
