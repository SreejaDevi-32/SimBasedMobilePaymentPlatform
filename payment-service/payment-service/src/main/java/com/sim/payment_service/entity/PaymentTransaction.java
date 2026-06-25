package com.sim.payment_service.entity;

import java.math.BigDecimal;

import org.springframework.stereotype.Indexed;

import com.sim.payment_service.systemconstants.PaymentMode;
import com.sim.payment_service.systemconstants.TransactionStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table (
		name = "transactions",
		uniqueConstraints = {
				@UniqueConstraint(columnNames = "transactionRef")
		},
		indexes = {
				@Index(columnList="userId"),
				@Index(columnList="transactionRef")
		}
		)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class PaymentTransaction extends BaseEntity{
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, updatable = false, unique = true)
	private String transactionRef;
	
	@Column(nullable = false)
	private Long userId;
	
	@Column(nullable = false, precision = 18, scale = 2)
	private BigDecimal amount;
	
	private int retryCount;
	
	private String failureReason;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private PaymentMode paymentMode;
	
	@Enumerated(EnumType.STRING)
	private TransactionStatus status;
	
	private String stripePaymentIntentId;
}
