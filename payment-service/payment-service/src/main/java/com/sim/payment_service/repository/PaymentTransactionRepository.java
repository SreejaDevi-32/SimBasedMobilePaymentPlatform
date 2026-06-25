package com.sim.payment_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sim.payment_service.entity.PaymentTransaction;

public interface PaymentTransactionRepository extends JpaRepository<PaymentTransaction, Long>{
	Optional<PaymentTransaction> findByTransactionRef(String transactionRef);

}
