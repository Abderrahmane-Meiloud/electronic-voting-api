package com.supnum.voting.exception;

public class CandidateNotFoundException extends RuntimeException {

    public CandidateNotFoundException(Long id) {
        super("Candidate not found with id: " + id);
    }
}
