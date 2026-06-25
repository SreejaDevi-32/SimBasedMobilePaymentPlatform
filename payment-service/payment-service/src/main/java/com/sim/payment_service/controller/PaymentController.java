package com.sim.payment_service.controller;

import java.math.BigDecimal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sim.payment_service.dto.PaymentInitiationResponse;
import com.sim.payment_service.entity.PaymentTransaction;
import com.sim.payment_service.service.PaymentService;
import com.stripe.exception.StripeException;


@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {
	
	public final PaymentService paymentService;

	public PaymentController(PaymentService paymentService) {
		super();
		this.paymentService = paymentService;
	}
	
	@PostMapping("/initiate")
	public ResponseEntity<PaymentInitiationResponse> initiatePayment(@RequestParam Long userId , 
			@RequestParam BigDecimal amount) throws StripeException {
		
		
		PaymentInitiationResponse response = paymentService.initiatePayment(userId, amount);
		
		return ResponseEntity.status(HttpStatus.OK)
				.body(response);
	}
	
	
	 @GetMapping("/{txRef}")
	public PaymentTransaction get(@PathVariable String txRef) {
		return paymentService.getByRef(txRef);
	}
	

}
