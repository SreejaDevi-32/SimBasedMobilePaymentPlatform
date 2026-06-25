package com.sim.user_service.exceptions;

public class ResourceConflictException extends RuntimeException{
	
	public ResourceConflictException() {
		super("Resource already present on the server");
	}
	
	public ResourceConflictException(String message) {
		super(message);
	}

}
