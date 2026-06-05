package com.supnum.voting.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.supnum.voting.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);
}
