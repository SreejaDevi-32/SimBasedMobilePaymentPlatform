package com.sim.user_service.exceptions;

public class ResourceNotFoundException extends GlobalException{

	public ResourceNotFoundException() {
		super("Resource Not Found on the server",GlobalErrorCode.NOT_FOUND);
	}
	
	public ResourceNotFoundException(String message) {
		super(message, GlobalErrorCode.NOT_FOUND);
	}
	
	public ResourceNotFoundException(String errorCode, String errorMessage) {
		super(errorCode, errorMessage);
		// TODO Auto-generated constructor stub
	}
}
