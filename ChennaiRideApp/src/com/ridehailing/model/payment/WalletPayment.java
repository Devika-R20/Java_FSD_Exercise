
package com.ridehailing.model.payment;

import com.ridehailing.model.common.Money;
import com.ridehailing.model.user.Customer;

public class WalletPayment implements Payable {

    private final Customer customer;

    private PaymentStatus status;
    private Money paidAmount;

    public WalletPayment(Customer customer) {

        if (customer == null) {
            throw new IllegalArgumentException(
                    "Customer cannot be null");
        }

        this.customer = customer;
        this.status = PaymentStatus.INITIATED;
        this.paidAmount = Money.zero();
    }

    @Override
    public boolean pay(Money amount) {

        if (status == PaymentStatus.SUCCESS) {
            return false;
        }

        if (amount == null || amount.isEqualTo(Money.zero())) {
            throw new IllegalArgumentException(
                    "Payment amount must be positive");
        }

        try {
            customer.debitWallet(amount);

            paidAmount = amount;
            status = PaymentStatus.SUCCESS;

            return true;

        } catch (IllegalStateException exception) {

            status = PaymentStatus.FAILED;
            return false;
        }
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public Money getPaidAmount() {
        return paidAmount;
    }
}
