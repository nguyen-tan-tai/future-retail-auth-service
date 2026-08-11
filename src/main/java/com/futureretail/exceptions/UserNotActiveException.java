package com.futureretail.exceptions;

public class UserNotActiveException extends RuntimeException {
    private static final long serialVersionUID = 4687177052797596142L;

    public UserNotActiveException(String message) {
        super(message);
    }
}
