package com.autoit.server.InspectionApi.exception;

public class DuplicateNameException extends Exception {
    public DuplicateNameException(String message) {
        super(message);
    }

    public DuplicateNameException(String message, Throwable cause) {
        super(message, cause);
    }
}