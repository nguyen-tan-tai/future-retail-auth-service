package com.futureretail.exceptions;

public class InvalidTokenException extends RuntimeException {
    private static final long serialVersionUID = -4882894202637186710L;

    public InvalidTokenException(String message) {
        super(message);
    }
}
