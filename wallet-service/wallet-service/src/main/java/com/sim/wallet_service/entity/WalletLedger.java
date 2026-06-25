package com.sim.wallet_service.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.sim.wallet_service.systemconstants.WalletTransactionType;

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
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(
		name = "wallet_ledger",
		uniqueConstraints = {
				@UniqueConstraint(columnNames ="transactionRef")
		},
		indexes = {
				@Index(columnList = "userId"),
				@Index(columnList = "transactionRef")
		}
		)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class WalletLedger extends  BaseEntity{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private Long userId;
	
	@Column(nullable = false , unique = true, updatable = false)
	private String transactionRef;
	
	@Column(nullable = false, precision = 18, scale = 2)
	private BigDecimal amount;
	
	@Enumerated(EnumType.STRING)
    @Column(nullable = false)
	private WalletTransactionType type;
}
