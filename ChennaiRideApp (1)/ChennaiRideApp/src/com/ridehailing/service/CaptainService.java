
package com.ridehailing.service;

import com.ridehailing.model.common.Money;
import com.ridehailing.model.user.Captain;
import com.ridehailing.model.user.CaptainStatus;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CaptainService {

    private final List<Captain> captains;

    public CaptainService() {
        this.captains = new ArrayList<>();
    }

    public void registerCaptain(Captain captain) {

        if (captain == null) {
            throw new IllegalArgumentException(
                    "Captain cannot be null");
        }

        if (captains.contains(captain)) {
            throw new IllegalStateException(
                    "Captain is already registered");
        }

        captains.add(captain);
    }

    public void verifyKyc(Captain captain) {

        validateCaptain(captain);
        captain.verifyKyc();
    }

    public void goOnline(Captain captain) {

        validateCaptain(captain);
        captain.goOnline();
    }

    public void goOffline(Captain captain) {

        validateCaptain(captain);
        captain.goOffline();
    }

    public void addDues(Captain captain, Money amount) {

        validateCaptain(captain);

        if (amount == null) {
            throw new IllegalArgumentException(
                    "Dues amount cannot be null");
        }

        captain.addOutstandingDues(amount);
    }

    public void payDues(Captain captain, Money amount) {

        validateCaptain(captain);

        if (amount == null ||
                amount.isEqualTo(Money.zero())) {
            throw new IllegalArgumentException(
                    "Payment amount must be positive");
        }

        captain.payOutstandingDues(amount);
    }

    public List<Captain> getAllCaptains() {
        return Collections.unmodifiableList(captains);
    }

    public List<Captain> getAvailableCaptains() {

        List<Captain> available = new ArrayList<>();

        for (Captain captain : captains) {
            if (captain.getStatus() == CaptainStatus.AVAILABLE) {
                available.add(captain);
            }
        }

        return Collections.unmodifiableList(available);
    }

    private void validateCaptain(Captain captain) {

        if (captain == null || !captains.contains(captain)) {
            throw new IllegalArgumentException(
                    "Captain is not registered");
        }
    }
}
