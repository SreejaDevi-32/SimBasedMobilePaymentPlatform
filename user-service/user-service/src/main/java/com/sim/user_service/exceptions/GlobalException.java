package com.sim.user_service.exceptions;

public class GlobalException extends RuntimeException{
	
	private final String errorCode;
	
	private final String errorMessage;

	public GlobalException(String errorCode, String errorMessage) {
		super();
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
	}
	
	public String getErrorCode() {
		return errorCode;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	

}
