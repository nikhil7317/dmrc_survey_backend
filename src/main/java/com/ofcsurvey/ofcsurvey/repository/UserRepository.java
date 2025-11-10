package com.ofcsurvey.ofcsurvey.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ofcsurvey.ofcsurvey.model.User;


public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
