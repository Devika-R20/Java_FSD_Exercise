
package com.ridehailing.exception;

public class InvalidBookingException extends RideHailingException {

    public InvalidBookingException(String message) {
        super(message);
    }

    public InvalidBookingException(String message, Throwable cause) {
        super(message, cause);
    }
}
