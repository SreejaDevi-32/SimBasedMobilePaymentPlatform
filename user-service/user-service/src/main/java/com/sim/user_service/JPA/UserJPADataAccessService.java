package com.sim.user_service.JPA;
import org.springframework.stereotype.Repository;

import com.sim.user_service.dao.UserDao;
import com.sim.user_service.dto.UserRequest;
import com.sim.user_service.entity.User;
import com.sim.user_service.repository.UserRepository;
import com.sim.user_service.systemconstants.KycStatus;
import com.sim.user_service.systemconstants.UserStatus;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Repository("jpa")
@Slf4j
public class UserJPADataAccessService implements UserDao {

    private final UserRepository userRepo;

    public UserJPADataAccessService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    @Transactional
    public User createUser(UserRequest userRequest) {

        log.info("Creating user with msisdn={}", userRequest.getMsisdn());

        userRepo.findByMsisdn(userRequest.getMsisdn())
                .ifPresent(u -> {
                    log.warn("User creation failed. User already exists with msisdn={}",
                             userRequest.getMsisdn());
                    throw new IllegalStateException("User already Exists");
                });

        User user = User.builder()
                .msisdn(userRequest.getMsisdn())
                .simId(userRequest.getSimId())
                .name(userRequest.getName())
                .email(userRequest.getEmail())
                .kycStatus(KycStatus.PENDING)
                .status(UserStatus.ACTIVE)
                .build();

        User savedUser = userRepo.save(user);

        log.info("User created successfully with id={} and msisdn={}",
                 savedUser.getId(), savedUser.getMsisdn());

        return savedUser;
    }

    @Override
    public User getUserByMsisdn(String msisdn) {

        log.debug("Fetching user with msisdn={}", msisdn);

        return userRepo.findByMsisdn(msisdn)
                .orElseThrow(() -> {
                    log.error("User not found with msisdn={}", msisdn);
                    return new EntityNotFoundException("User not found");
                });
    }

    @Override
    @Transactional
    public User updateKycStatus(String msisdn, KycStatus status) {

        log.info("Updating KYC status for msisdn={} to {}", msisdn, status);

        User user = getUserByMsisdn(msisdn);
        user.setKycStatus(status);

        User updatedUser = userRepo.save(user);

        log.info("KYC status updated successfully for msisdn={} to {}",
                 msisdn, status);

        return updatedUser;
    }
}
