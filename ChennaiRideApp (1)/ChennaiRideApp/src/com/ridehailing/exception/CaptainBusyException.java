
package com.ridehailing.exception;

public class CaptainBusyException extends RideHailingException {

    public CaptainBusyException(String message) {
        super(message);
    }

    public CaptainBusyException(String message, Throwable cause) {
        super(message, cause);
    }
}
