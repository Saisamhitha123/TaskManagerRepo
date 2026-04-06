package com.usermanagement.domain.service.impl;

import com.usermanagement.domain.exception.TokenExpiredException;
import com.usermanagement.domain.model.User;
import com.usermanagement.domain.model.VerificationToken;
import com.usermanagement.domain.repository.UserServiceRepository;
import com.usermanagement.domain.repository.VerificationTokenRepository;
import com.usermanagement.domain.service.UserService;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.cache.annotation.Cacheable;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl  implements UserService {


    @Autowired
    UserServiceRepository userServiceRepository;

    @Autowired
    private VerificationTokenRepository _verificationTokenRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Override
    public User register(User user) {
        return userServiceRepository.save(user);
    }

    @Override
    public void signout(User user) {
         userServiceRepository.save(user);

    }

    @Override
    public void createVerificationToken(User user, String token) {
        _verificationTokenRepository.save(new VerificationToken(token, user));

    }

    @Override
    @Transactional
    public boolean validateTokenAndEnableUser(String token) throws TokenExpiredException {
        VerificationToken verificationToken = _verificationTokenRepository.findByToken(token);
        if (verificationToken == null) {
            return false;
        }
        if (verificationToken.getExpirationDate().getTime() > System.currentTimeMillis()) {
            User user = verificationToken.getUser();
            if (!user.isEnabled()) {
                user.setEnabled(true);
                userServiceRepository.save(user);
                _verificationTokenRepository.delete(verificationToken);
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }    }

    @Override
    public User autheticateUser(User user) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getEmail(),
                        user.getPassword()
                )

        );

        return userServiceRepository.findByEmail(user.getEmail())
                .orElseThrow();
    }
    private final MeterRegistry registry;


    public UserServiceImpl(MeterRegistry registry) {
        this.registry = registry;
    }

    @Cacheable(value = "users", key = "#id")
    public User getUser(User user)
    {
        return userServiceRepository.getReferenceById(user.getUserId());
    }

    public String createUser(String name) {
        registry.counter("user.create.count").increment();
        return "User Created";
    }



}
