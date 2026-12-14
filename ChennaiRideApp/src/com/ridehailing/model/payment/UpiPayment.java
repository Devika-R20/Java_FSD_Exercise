
package com.ridehailing.model.payment;

import com.ridehailing.model.common.Money;
import java.util.Random;

public class UpiPayment implements Payable {

    private static final Random RANDOM = new Random(12345);

    private PaymentStatus status;
    private Money paidAmount;
    private String transactionReference;

    private final boolean serviceAvailable;

    public UpiPayment() {
        this(true);
    }

    public UpiPayment(boolean serviceAvailable) {
        this.status = PaymentStatus.INITIATED;
        this.paidAmount = Money.zero();
        this.transactionReference = null;
        this.serviceAvailable = serviceAvailable;
    }

    @Override
    public boolean pay(Money amount) {

        if (amount == null || amount.isEqualTo(Money.zero())) {
            throw new IllegalArgumentException(
                    "Payment amount must be positive");
        }

        if (!serviceAvailable) {
            status = PaymentStatus.PENDING;
            return false;
        }

        paidAmount = amount;
        transactionReference = generateReference();
        status = PaymentStatus.SUCCESS;

        return true;
    }

    private String generateReference() {

        long number = 100000000000L
                + RANDOM.nextLong(900000000000L);

        return String.valueOf(number);
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public Money getPaidAmount() {
        return paidAmount;
    }

    public String getTransactionReference() {
        return transactionReference;
    }
}
