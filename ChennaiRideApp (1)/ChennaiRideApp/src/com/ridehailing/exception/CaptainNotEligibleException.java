
package com.ridehailing.exception;

public class CaptainNotEligibleException extends RideHailingException {

    public CaptainNotEligibleException(String message) {
        super(message);
    }

    public CaptainNotEligibleException(String message, Throwable cause) {
        super(message, cause);
    }
}
