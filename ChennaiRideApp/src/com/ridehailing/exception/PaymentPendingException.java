
package com.ridehailing.exception;

public class PaymentPendingException extends RideHailingException {

    public PaymentPendingException(String message) {
        super(message);
    }

    public PaymentPendingException(String message, Throwable cause) {
        super(message, cause);
    }
}
