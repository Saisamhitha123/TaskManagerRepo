package com.usermanagement.interfaces.http;

import com.usermanagement.domain.exception.TokenExpiredException;
import com.usermanagement.domain.model.Status;
import com.usermanagement.domain.model.User;
import com.usermanagement.domain.service.JWTService.JwtService;
import com.usermanagement.domain.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController("/v1")




public class UserServiceController {

    private static final Logger log = LoggerFactory.getLogger(UserServiceController.class);


    @Autowired
    public UserService userService;

    @Autowired
    public JwtService jwtService;


    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user,HttpServletRequest request)
    {
        log.info("Fetching user with id {}", user.getUserId() );

        User userEntity =  userService.register(user);
        String token = UUID.randomUUID().toString();
        String applicationUrl = getApplicationUrl(request) + "/verifyRegistration?token=" + token;
        userService.createVerificationToken(userEntity, token);
        System.out.println("Verification token created for user: " + userEntity.getEmail());
        System.out.println("Verification url: " + applicationUrl);
        return new ResponseEntity<>(user, HttpStatus.OK);

    }

    private String getApplicationUrl(HttpServletRequest request) {
        return request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + request.getContextPath();
    }


    @PostMapping("/verifyRegistration")
    public String verifyRegistration(@RequestParam String token) throws TokenExpiredException {
        boolean isValid = userService.validateTokenAndEnableUser(token);
        if (!isValid) {
            return "Invalid token";
        }
        return "User enabled successfully";
    }


    @PostMapping("/signIn")
    public ResponseEntity<User> authenticate(@RequestBody User user) {
        User authenticatedUser = userService.autheticateUser(user);
        UserDetails userDetails = org.springframework.security.core.userdetails.User
                .withUsername(authenticatedUser.getEmail())
                .password(authenticatedUser.getPassword()) // hashed
                .authorities(authenticatedUser.getRole())
                .build();
        String jwtToken = jwtService.generateToken(userDetails);


        return null;
    }

    @PatchMapping("/signOut")
    public ResponseEntity<String> signOut(@RequestBody User user) {

        user.setStatus(Status.OFFLINE);
        userService.signout(user);
        return null;
    }


}
