package org.exceptions;

public class NegativeValueException extends RuntimeException {

    public NegativeValueException() {
    }

    public NegativeValueException(String message) {
        super(message);
    }
}
