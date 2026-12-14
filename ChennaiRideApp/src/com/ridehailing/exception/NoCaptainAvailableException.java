
package com.ridehailing.exception;

public class NoCaptainAvailableException extends RideHailingException {

    public NoCaptainAvailableException(String message) {
        super(message);
    }

    public NoCaptainAvailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
