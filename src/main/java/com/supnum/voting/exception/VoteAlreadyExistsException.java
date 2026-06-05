package com.supnum.voting.exception;

public class VoteAlreadyExistsException extends RuntimeException {

    public VoteAlreadyExistsException(Long userId, Long electionId) {
        super("User " + userId + " has already voted in election " + electionId);
    }
}
