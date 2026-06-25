package com.sim.payment_service.dao;

import java.math.BigDecimal;

import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;

public interface StripePaymentDao {
	public PaymentIntent createPaymentIntent(BigDecimal amount,String txRef,
            Long userId) throws StripeException;

}
