package com.sim.user_service.dto;

import com.sim.user_service.systemconstants.KycStatus;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequest {
	
	@NotEmpty(message = "msisdn can not be a null or empty")
	private String msisdn;
	
	@NotBlank
	private String simId;
	
	@NotEmpty(message = "Name can not be a null or empty")
    @Size(min = 5, max = 30, message = "The length of the accounts name should be between 5 and 30")
	private String name;
	
	@NotEmpty(message = "Email address can not be a null or empty")
    @Email(message = "Email address should be a valid value")
    private String email;
    
}
