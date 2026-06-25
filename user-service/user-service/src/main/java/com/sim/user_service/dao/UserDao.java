package com.sim.user_service.dao;

import com.sim.user_service.dto.UserRequest;
import com.sim.user_service.entity.User;
import com.sim.user_service.systemconstants.KycStatus;

public interface UserDao {

    User createUser(UserRequest userRequest);

    User getUserByMsisdn(String msisdn);

    User updateKycStatus(String msisdn, KycStatus status);
}

