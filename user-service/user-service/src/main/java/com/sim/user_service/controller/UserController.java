package com.sim.user_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sim.user_service.dto.ResponseDto;
import com.sim.user_service.dto.UserRequest;
import com.sim.user_service.entity.User;
import com.sim.user_service.service.UserService;
import com.sim.user_service.systemconstants.KycStatus;
import com.sim.user_service.systemconstants.UserConstants;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<ResponseDto> createUser(@Valid @RequestBody UserRequest userRequest) {
    	 User savedUser = userService.createUser(userRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
               // .body(userService.createUser(userRequest));
        		.body(new ResponseDto(UserConstants.STATUS_201, UserConstants.MESSAGE_201));
    	
    }

    @GetMapping("/{msisdn}")
    public ResponseEntity<User> getUser(@PathVariable String msisdn) {
    	User user = userService.getUserByMsisdn(msisdn);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

    @PatchMapping("/{msisdn}/kyc")
    public ResponseEntity<ResponseDto> updateKyc(
            @PathVariable String msisdn,
            @RequestParam KycStatus status) {
    	User user = userService.updateKycStatus(msisdn, status);
    	if(user != null) {
    		 return ResponseEntity
                     .status(org.springframework.http.HttpStatus.OK)
                     .body(new ResponseDto(UserConstants.STATUS_200, UserConstants.MESSAGE_200));
    	}
    	else {
    		return ResponseEntity
                    .status(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseDto(UserConstants.STATUS_500,
                            UserConstants.MESSAGE_500_UPDATE));
    	}
    }
}
