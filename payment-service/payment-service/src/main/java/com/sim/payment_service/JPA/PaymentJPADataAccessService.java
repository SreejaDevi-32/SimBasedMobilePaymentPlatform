package com.sim.payment_service.JPA;

import java.math.BigDecimal;

import org.springframework.stereotype.Repository;

import com.sim.payment_service.dao.PaymentDao;
import com.sim.payment_service.dao.StripePaymentDao;
import com.sim.payment_service.dto.PaymentInitiationResponse;
import com.sim.payment_service.dto.TransactionRefGenerator;
import com.sim.payment_service.entity.PaymentTransaction;
import com.sim.payment_service.repository.PaymentTransactionRepository;
import com.sim.payment_service.systemconstants.PaymentMode;
import com.sim.payment_service.systemconstants.TransactionStatus;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;

import jakarta.transaction.Transactional;

@Repository
public class PaymentJPADataAccessService implements PaymentDao {
	
private final PaymentTransactionRepository repo;
	
	private final StripePaymentDao stripeService;

	public PaymentJPADataAccessService(PaymentTransactionRepository repo, StripePaymentDao stripeService) {
		super();
		this.repo = repo;
		this.stripeService = stripeService;
	}

	@Override
	@Transactional
	public PaymentInitiationResponse initiatePayment(Long userId, BigDecimal ampunt) throws StripeException {
		// TODO Auto-generated method stub
		PaymentTransaction tx = new PaymentTransaction();
		tx.setTransactionRef(TransactionRefGenerator.generate());
		tx.setUserId(userId);
		tx.setAmount(ampunt);
		tx.setPaymentMode(PaymentMode.CARD);
		tx.setStatus(TransactionStatus.INITIATED);
		
		repo.save(tx);
		
		PaymentIntent intent = stripeService.createPaymentIntent(ampunt, tx.getTransactionRef(), userId);
		
		tx.setStripePaymentIntentId(intent.getId());
		tx.setStatus(TransactionStatus.PROCESSING);
		
		return new PaymentInitiationResponse(tx.getTransactionRef(), intent.getClientSecret());
	}
	
	
	

	@Override
	public void handleSuccess(String txRef) {
		// TODO Auto-generated method stub
		PaymentTransaction tx = repo.findByTransactionRef(txRef).orElseThrow();
		
		if(tx.getStatus() == TransactionStatus.WALLET_DEBITED) {
			return;
		}
		
	}

	@Override
	public void handleFailure(String txRef, String reason) {
		// TODO Auto-generated method stub
		PaymentTransaction tx = repo.findByTransactionRef(txRef).orElseThrow();
        tx.setStatus(TransactionStatus.FAILED);
        tx.setFailureReason(reason);
	}
	
	public PaymentTransaction getByRef(String txRef) {
        return repo.findByTransactionRef(txRef).orElseThrow();
    }

}
