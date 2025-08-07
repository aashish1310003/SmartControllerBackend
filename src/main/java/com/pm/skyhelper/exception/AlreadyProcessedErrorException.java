package com.pm.skyhelper.exception;

public class AlreadyProcessedErrorException extends RuntimeException {
    public AlreadyProcessedErrorException(String message) {
        super(message);
    }
}
