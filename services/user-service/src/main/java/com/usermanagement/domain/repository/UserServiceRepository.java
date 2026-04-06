package com.usermanagement.domain.repository;

import com.usermanagement.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserServiceRepository extends JpaRepository<User,Long> {

    Optional<User> findByEmail(String email);

}
