package com.sim.payment_service.dto;

import com.github.f4b6a3.ulid.UlidCreator;

public class TransactionRefGenerator {
	private TransactionRefGenerator() { }
	
	public static String generate() {
		return "TXN_"+UlidCreator.getUlid().toString();
	}

}
