
package com.ridehailing.model.user;

import com.ridehailing.model.common.Location;
import com.ridehailing.model.common.Money;
import com.ridehailing.model.vehicle.Vehicle;

public class Captain extends User {

    private final Vehicle vehicle;

    private CaptainStatus status;

    private double preferredTripKm;

    private Money outstandingDues;

    private int acceptedRides;
    private int offeredRides;

    private boolean flagged;

    // Constructor 1: Default preferred trip distance is 60 km
    public Captain(String id, String name, String phone,
                   Location location, Vehicle vehicle) {

        this(id, name, phone, location, vehicle, 60.0);
    }

    // Constructor 2: Custom preferred trip distance
    public Captain(String id, String name, String phone,
                   Location location, Vehicle vehicle,
                   double preferredTripKm) {

        super(id, name, phone, location);

        if (!id.matches("CAP-\\d{4,}")) {
            throw new IllegalArgumentException(
                    "Captain ID must start with CAP-");
        }

        if (vehicle == null) {
            throw new IllegalArgumentException(
                    "Vehicle cannot be null");
        }

        if (preferredTripKm <= 0) {
            throw new IllegalArgumentException(
                    "Preferred trip distance must be positive");
        }

        this.vehicle = vehicle;
        this.preferredTripKm = preferredTripKm;

        this.status = CaptainStatus.KYC_PENDING;
        this.outstandingDues = Money.zero();

        this.acceptedRides = 0;
        this.offeredRides = 0;

        this.flagged = false;
    }

    // Constructor 3: Default vehicle and trip distance are not provided
    // This constructor is intentionally omitted because every captain
    // must have an assigned vehicle.

    @Override
    public String getRole() {
        return "CAPTAIN";
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public CaptainStatus getStatus() {
        return status;
    }

    public double getPreferredTripKm() {
        return preferredTripKm;
    }

    public Money getOutstandingDues() {
        return outstandingDues;
    }

    public int getAcceptedRides() {
        return acceptedRides;
    }

    public int getOfferedRides() {
        return offeredRides;
    }

    public boolean isFlagged() {
        return flagged;
    }

    public double getAcceptanceRate() {

        if (offeredRides == 0) {
            return 0.0;
        }

        return (double) acceptedRides / offeredRides * 100.0;
    }

    public void verifyKyc() {

        if (status != CaptainStatus.KYC_PENDING) {
            throw new IllegalStateException(
                    "Captain KYC is not pending");
        }

        status = CaptainStatus.OFFLINE;
    }

    public void goOnline() {

        if (status != CaptainStatus.OFFLINE) {
            throw new IllegalStateException(
                    "Captain must be offline before going online");
        }

        status = CaptainStatus.AVAILABLE;
    }

    public void goOffline() {

        if (status == CaptainStatus.ON_RIDE) {
            throw new IllegalStateException(
                    "Captain cannot go offline during a ride");
        }

        if (status != CaptainStatus.AVAILABLE
                && status != CaptainStatus.ONLINE) {
            throw new IllegalStateException(
                    "Captain is not currently online");
        }

        status = CaptainStatus.OFFLINE;
    }

    public void startRide() {

        if (status != CaptainStatus.AVAILABLE) {
            throw new IllegalStateException(
                    "Captain is not available");
        }

        status = CaptainStatus.ON_RIDE;
    }

    public void finishRide() {

        if (status != CaptainStatus.ON_RIDE) {
            throw new IllegalStateException(
                    "Captain is not on a ride");
        }

        status = CaptainStatus.AVAILABLE;
    }

    public void setPreferredTripKm(double distanceKm) {

        if (distanceKm <= 0) {
            throw new IllegalArgumentException(
                    "Preferred trip distance must be positive");
        }

        preferredTripKm = distanceKm;
    }

    public boolean prefersTrip(double distanceKm) {
        return distanceKm <= preferredTripKm;
    }

    public void addOutstandingDues(Money amount) {

        if (amount == null) {
            throw new IllegalArgumentException(
                    "Dues cannot be null");
        }

        outstandingDues = outstandingDues.plus(amount);
    }

    public void payOutstandingDues(Money amount) {

        if (amount == null || amount.isEqualTo(Money.zero())) {
            throw new IllegalArgumentException(
                    "Payment amount must be positive");
        }

        outstandingDues = outstandingDues.minus(amount);
    }

    public void recordOffer() {
        offeredRides++;
    }

    public void recordAcceptedRide() {
        acceptedRides++;
    }

    @Override
    public void receiveRating(int rating) {

        super.receiveRating(rating);

        if (getRatingCount() >= 5 && getAverageRating() < 4.0) {
            flagged = true;
        }
    }
}
