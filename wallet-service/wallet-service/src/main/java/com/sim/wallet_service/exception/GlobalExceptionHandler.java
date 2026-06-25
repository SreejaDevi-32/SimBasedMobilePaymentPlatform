package com.sim.wallet_service.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import com.sim.commonlib.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGlobalException(Exception exception, WebRequest webRequest)
	{
		
		  ErrorResponse errorResponse = new ErrorResponse(
		  webRequest.getDescription(false), HttpStatus.NOT_FOUND,
		  exception.getMessage(), LocalDateTime.now() );
		 
		return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
	 
	}
	
	

}
