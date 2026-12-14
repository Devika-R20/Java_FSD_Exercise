
package com.ridehailing.exception;

public class InvalidOtpException extends RideHailingException {

    private final int attemptsLeft;

    public InvalidOtpException(String message, int attemptsLeft) {
        super(message);

        if (attemptsLeft < 0) {
            throw new IllegalArgumentException(
                    "Attempts left cannot be negative");
        }

        this.attemptsLeft = attemptsLeft;
    }

    public int getAttemptsLeft() {
        return attemptsLeft;
    }
}
