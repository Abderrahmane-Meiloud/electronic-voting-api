package com.supnum.voting.exception;

public class ElectionNotFoundException extends RuntimeException {

    public ElectionNotFoundException(Long id) {
        super("Election not found with id: " + id);
    }
}
