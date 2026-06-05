package com.supnum.voting.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.supnum.voting.entity.Candidate;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {

    List<Candidate> findByElectionId(Long electionId);
}
