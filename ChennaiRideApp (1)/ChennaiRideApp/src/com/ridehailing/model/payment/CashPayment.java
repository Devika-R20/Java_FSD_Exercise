

package com.ridehailing.model.payment;

import com.ridehailing.model.common.Money;

public class CashPayment implements Payable {

    private PaymentStatus status;
    private Money paidAmount;

    public CashPayment() {
        this.status = PaymentStatus.INITIATED;
        this.paidAmount = Money.zero();
    }

    @Override
    public boolean pay(Money amount) {

        if (amount == null || amount.isEqualTo(Money.zero())) {
            throw new IllegalArgumentException(
                    "Payment amount must be positive");
        }

        paidAmount = amount;
        status = PaymentStatus.SUCCESS;

        return true;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public Money getPaidAmount() {
        return paidAmount;
    }
}
