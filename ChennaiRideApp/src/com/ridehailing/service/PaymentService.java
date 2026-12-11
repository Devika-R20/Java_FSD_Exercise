
package com.ridehailing.service;

import com.ridehailing.model.common.Money;
import com.ridehailing.model.payment.Payable;

public class PaymentService {

    public boolean processPayment(Payable payable, Money amount) {

        if (payable == null) {
            throw new IllegalArgumentException(
                    "Payment method cannot be null");
        }

        if (amount == null || amount.isEqualTo(Money.zero())) {
            throw new IllegalArgumentException(
                    "Payment amount must be positive");
        }

        return payable.pay(amount);
    }
}
