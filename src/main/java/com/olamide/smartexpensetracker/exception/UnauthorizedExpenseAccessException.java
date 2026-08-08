package com.olamide.smartexpensetracker.exception;

public class UnauthorizedExpenseAccessException extends RuntimeException {
    public UnauthorizedExpenseAccessException(String message) {
        super (message);
    }
}
