package org.exceptions;

public class UserNotFoundedException extends RuntimeException {
    public UserNotFoundedException(String message) {
        super(message);
    }
}
