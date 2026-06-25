package com.sim.user_service.service;

import org.springframework.stereotype.Service;

import com.sim.user_service.dao.UserDao;
import com.sim.user_service.dto.UserRequest;
import com.sim.user_service.entity.User;
import com.sim.user_service.systemconstants.KycStatus;

@Service
public class UserService {

    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public User createUser(UserRequest userRequest) {
        return userDao.createUser(userRequest);
    }

    public User getUserByMsisdn(String msisdn) {
        return userDao.getUserByMsisdn(msisdn);
    }

    public User updateKycStatus(String msisdn, KycStatus status) {
        // business rules can be enforced here
        return userDao.updateKycStatus(msisdn, status);
    }
}

