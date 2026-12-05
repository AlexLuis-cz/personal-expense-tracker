package org.exceptions;

public class FailedToCreateExpenseException extends RuntimeException {

    public FailedToCreateExpenseException(String message) {
        super(message);
    }

}
