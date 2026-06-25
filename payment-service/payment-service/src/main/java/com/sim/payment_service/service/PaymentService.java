package com.sim.payment_service.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.sim.payment_service.dao.PaymentDao;
import com.sim.payment_service.dao.StripePaymentDao;
import com.sim.payment_service.dto.PaymentInitiationResponse;
import com.sim.payment_service.entity.PaymentTransaction;
import com.sim.payment_service.repository.PaymentTransactionRepository;
import com.stripe.exception.StripeException;

@Service
public class PaymentService {
	
	public final PaymentDao paymentDao;

	public PaymentService(PaymentDao paymentDao) {
		super();
		this.paymentDao = paymentDao;
	}

	
	public PaymentInitiationResponse initiatePayment(Long userId, BigDecimal ampunt) throws StripeException {
		
		return paymentDao.initiatePayment(userId, ampunt);
	}

	public void handleSuccess(String txRef) {
		// TODO Auto-generated method stub
		
		 paymentDao.handleSuccess(txRef);
		
	}


	public void handleFailure(String txRef, String reason) {
		// TODO Auto-generated method stub
		paymentDao.handleFailure(txRef, reason);
	}
	
	public PaymentTransaction getByRef(String txRef) {
        return paymentDao.getByRef(txRef);
    }
	

}
