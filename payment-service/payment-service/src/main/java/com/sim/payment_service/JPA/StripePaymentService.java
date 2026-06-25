package com.sim.payment_service.JPA;

import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import com.sim.payment_service.dao.StripePaymentDao;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;

import jakarta.annotation.PostConstruct;

@Repository
public class StripePaymentService implements  StripePaymentDao{
	
	@Value("${stripe.secret.key}")
	private String stripeKey;
	
	@PostConstruct
	void init() {
		Stripe.apiKey= stripeKey;
	}

	@Override
	public PaymentIntent createPaymentIntent(BigDecimal amount, String txRef, Long userId) throws StripeException {
		
		long stripeAmount = amount
                .multiply(BigDecimal.valueOf(100))
                .longValue();
		
		PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
											.setAmount(stripeAmount)
											.setCurrency("usd")
											.putMetadata("transactionRef", txRef)
											.putMetadata("userId", userId.toString())
											.build();

			return PaymentIntent.create(params);
	}
	
	
	

}
