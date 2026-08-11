package com.futureretail.exceptions;

public class AuthenticationException extends RuntimeException {
    private static final long serialVersionUID = 2593652167250470L;

    public AuthenticationException(String message) {
        super(message);
    }
}
