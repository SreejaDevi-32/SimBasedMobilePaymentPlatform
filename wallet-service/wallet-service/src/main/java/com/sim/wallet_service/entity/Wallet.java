package com.sim.wallet_service.entity;

import java.math.BigDecimal;

import com.sim.wallet_service.systemconstants.Status;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "wallet",
		uniqueConstraints = {
				@UniqueConstraint(columnNames = "user_id")
		})

@Data @NoArgsConstructor @AllArgsConstructor @Builder
@Getter @Setter
public class Wallet {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "user_id", nullable = false, unique = true)
	private Long userId;
	
	@Column(nullable = false, precision=19, scale=4)
	private BigDecimal balance;
	
	@Enumerated(EnumType.STRING)
	private Status status;

}
