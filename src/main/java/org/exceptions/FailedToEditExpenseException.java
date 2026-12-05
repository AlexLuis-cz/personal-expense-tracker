package org.exceptions;

public class FailedToEditExpenseException extends RuntimeException {
    public FailedToEditExpenseException(String message) {
        super(message);
    }
}
