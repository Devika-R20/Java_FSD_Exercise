
package com.ridehailing.exception;

public class OutOfServiceAreaException extends RideHailingException {

    public OutOfServiceAreaException(String message) {
        super(message);
    }

    public OutOfServiceAreaException(String message, Throwable cause) {
        super(message, cause);
    }
}
