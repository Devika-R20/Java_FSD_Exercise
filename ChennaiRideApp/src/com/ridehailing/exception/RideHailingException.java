
package com.ridehailing.exception;

public class RideHailingException extends Exception {

    public RideHailingException(String message) {
        super(message);
    }

    public RideHailingException(String message, Throwable cause) {
        super(message, cause);
    }
}
