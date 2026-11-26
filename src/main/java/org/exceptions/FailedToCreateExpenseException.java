package org.exceptions;

public class FailedToCreateExpenseException extends RuntimeException {

    public FailedToCreateExpenseException() {
    }

    public FailedToCreateExpenseException(String message) {
        super(message);
    }
}
