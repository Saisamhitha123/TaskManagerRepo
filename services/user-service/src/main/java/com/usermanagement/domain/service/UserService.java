package com.usermanagement.domain.service;

import com.usermanagement.domain.exception.TokenExpiredException;
import com.usermanagement.domain.model.User;

public interface UserService {

    public User register(User user);


    public void signout(User user);

    void createVerificationToken(User user, String token);

    boolean validateTokenAndEnableUser(String token) throws TokenExpiredException;

    User autheticateUser(User user);



}
