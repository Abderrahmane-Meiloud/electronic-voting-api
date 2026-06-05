package com.supnum.voting.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.supnum.voting.entity.Election;

public interface ElectionRepository extends JpaRepository<Election, Long> {
}
