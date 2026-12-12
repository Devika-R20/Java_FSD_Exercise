
package com.ridehailing.model.user;

import com.ridehailing.model.common.Location;
import com.ridehailing.model.common.Money;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Customer extends User {

    private final String upiId;

    private Money walletBalance;
    private Money outstandingFees;

    private final List<String> rideHistory;
    private final Set<String> usedCoupons;

    public Customer(String id, String name, String phone,
                    Location location, String upiId) {

        super(id, name, phone, location);

        if (!id.matches("CUS-\\d{4,}")) {
            throw new IllegalArgumentException(
                    "Customer ID must start with CUS-");
        }

        if (upiId == null || !upiId.matches(".+@.+")) {
            throw new IllegalArgumentException(
                    "Invalid UPI ID. Example: devika@upi");
        }

        this.upiId = upiId;
        this.walletBalance = Money.zero();
        this.outstandingFees = Money.zero();

        this.rideHistory = new ArrayList<>();
        this.usedCoupons = new HashSet<>();
    }

    @Override
    public String getRole() {
        return "CUSTOMER";
    }

    public String getUpiId() {
        return upiId;
    }

    public Money getWalletBalance() {
        return walletBalance;
    }

    public Money getOutstandingFees() {
        return outstandingFees;
    }

    public List<String> getRideHistory() {
        return Collections.unmodifiableList(rideHistory);
    }

    public Set<String> getUsedCoupons() {
        return Collections.unmodifiableSet(usedCoupons);
    }

    public void topUpWallet(Money amount) {

        if (amount == null || amount.isEqualTo(Money.zero())) {
            throw new IllegalArgumentException(
                    "Top-up amount must be positive");
        }

        if (amount.isGreaterThan(Money.of(10000))) {
            throw new IllegalArgumentException(
                    "Maximum wallet top-up is ₹10,000");
        }

        walletBalance = walletBalance.plus(amount);
    }

    public void debitWallet(Money amount) {

        if (amount == null || amount.isEqualTo(Money.zero())) {
            throw new IllegalArgumentException(
                    "Debit amount must be positive");
        }

        if (walletBalance.isLessThan(amount)) {
            throw new IllegalStateException(
                    "Insufficient wallet balance");
        }

        walletBalance = walletBalance.minus(amount);
    }

    public void addRideToHistory(String rideId) {

        if (rideId == null || rideId.isBlank()) {
            throw new IllegalArgumentException(
                    "Ride ID cannot be empty");
        }

        rideHistory.add(rideId);
    }

    public boolean hasUsedCoupon(String couponCode) {
        return usedCoupons.contains(couponCode);
    }

    public void markCouponAsUsed(String couponCode) {

        if (couponCode == null || couponCode.isBlank()) {
            throw new IllegalArgumentException(
                    "Coupon code cannot be empty");
        }

        if (!usedCoupons.add(couponCode)) {
            throw new IllegalStateException(
                    "Coupon has already been used");
        }
    }

    public void addOutstandingFees(Money amount) {

        if (amount == null) {
            throw new IllegalArgumentException(
                    "Fee amount cannot be null");
        }

        outstandingFees = outstandingFees.plus(amount);
    }

    public void payOutstandingFees(Money amount) {

        if (amount == null || amount.isEqualTo(Money.zero())) {
            throw new IllegalArgumentException(
                    "Payment amount must be positive");
        }

        outstandingFees = outstandingFees.minus(amount);
    }
}
