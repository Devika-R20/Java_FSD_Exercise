
package com.ridehailing.model.ride;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.ridehailing.model.common.Location;
import com.ridehailing.model.common.Money;
import com.ridehailing.model.user.Captain;
import com.ridehailing.model.user.Customer;
import com.ridehailing.model.vehicle.VehicleType;
import com.ridehailing.exception.InvalidRideStatusException;
import com.ridehailing.exception.InvalidOtpException;

public class Ride {

    private static int rideCounter = 5000;

    private final String id;
    private final Customer customer;
    private Captain captain;

    private final Location pickup;
    private Location drop;
    private Location currentLocation;

    private final VehicleType vehicleType;
    private final LocalDateTime requestedAt;

    private final String otp;
    private int otpAttempts;

    private RideStatus status;

    private LocalDateTime assignedAt;
    private LocalDateTime expectedArrivalAt;
    private LocalDateTime tripStartedAt;
    private LocalDateTime expectedDropAt;

    private boolean destinationChanged;
    private boolean destinationReached;
    private boolean paid;

    private double actualDistanceKm;

    private Money cancellationFee;

    private final List<TimelineEntry> timeline;

    public Ride(
            Customer customer,
            Location pickup,
            Location drop,
            VehicleType vehicleType,
            LocalDateTime requestedAt,
            String otp) {

        if (customer == null || pickup == null || drop == null
                || vehicleType == null || requestedAt == null) {
            throw new IllegalArgumentException("Ride details cannot be null");
        }

        if (otp == null || !otp.matches("\\d{4}")) {
            throw new IllegalArgumentException("OTP must contain 4 digits");
        }

        this.id = "RIDE-" + (++rideCounter);
        this.customer = customer;
        this.pickup = pickup;
        this.drop = drop;
        this.currentLocation = pickup;
        this.vehicleType = vehicleType;
        this.requestedAt = requestedAt;
        this.otp = otp;

        this.status = RideStatus.REQUESTED;
        this.otpAttempts = 0;
        this.destinationChanged = false;
        this.destinationReached = false;
        this.paid = false;
        this.actualDistanceKm = 0.0;
        this.cancellationFee = Money.zero();

        this.timeline = new ArrayList<>();

        addTimelineEntry(requestedAt, "Ride requested");
    }

    public String getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Captain getCaptain() {
        return captain;
    }

    public Location getPickup() {
        return pickup;
    }

    public Location getDrop() {
        return drop;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public RideStatus getStatus() {
        return status;
    }

    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }

    public Money getCancellationFee() {
        return cancellationFee;
    }

    public double actualDistanceKm() {
        return actualDistanceKm;
    }

    public boolean isDestinationChanged() {
        return destinationChanged;
    }

    public boolean isPaid() {
        return paid;
    }

    public void assignCaptain(
            Captain captain,
            LocalDateTime at,
            LocalDateTime eta) throws InvalidRideStatusException {

        requireStatus(RideStatus.REQUESTED);

        if (captain == null || at == null || eta == null) {
            throw new IllegalArgumentException("Captain and times cannot be null");
        }

        if (captain.getVehicle().getType() != vehicleType) {
            throw new IllegalArgumentException("Vehicle type does not match");
        }

        if (eta.isBefore(at)) {
            throw new IllegalArgumentException("ETA cannot be before assignment");
        }

        this.captain = captain;
        this.assignedAt = at;
        this.expectedArrivalAt = eta;
        this.status = RideStatus.CAPTAIN_ASSIGNED;

        addTimelineEntry(at, "Captain assigned: " + captain.getName());
    }

    public void markArrived(LocalDateTime at)
            throws InvalidRideStatusException {

        requireStatus(RideStatus.CAPTAIN_ASSIGNED);

        if (at == null || at.isBefore(expectedArrivalAt)) {
            throw new IllegalArgumentException("Captain cannot arrive before ETA");
        }

        if (captain.getLocation().distanceTo(pickup) > 0.1) {
            throw new IllegalArgumentException("Captain is not within 100 metres of pickup");
        }

        this.status = RideStatus.CAPTAIN_ARRIVED;
        this.currentLocation = pickup;

        addTimelineEntry(at, "Captain arrived at pickup");
    }

    public String revealOtpTo(Customer requestingCustomer) {

        if (requestingCustomer != customer) {
            throw new IllegalArgumentException("Only the ride customer can view the OTP");
        }

        return otp;
    }

    public void start(
            String enteredOtp,
            LocalDateTime at,
            int estimatedTripMinutes)
            throws InvalidRideStatusException, InvalidOtpException {

        requireStatus(RideStatus.CAPTAIN_ARRIVED);

        if (at == null || estimatedTripMinutes < 1) {
            throw new IllegalArgumentException("Invalid trip time");
        }

        if (enteredOtp == null || !otp.equals(enteredOtp)) {

            otpAttempts++;

            int attemptsLeft = 3 - otpAttempts;

            if (attemptsLeft == 0) {
                status = RideStatus.CANCELLED;
                cancellationFee = Money.zero();
                addTimelineEntry(at, "Ride cancelled: OTP_FAILED");
            }

            throw new InvalidOtpException(
                    "Incorrect OTP. Attempts left: " + attemptsLeft,
                    attemptsLeft
            );
        }

        this.status = RideStatus.IN_PROGRESS;
        this.tripStartedAt = at;
        this.expectedDropAt = at.plusMinutes(estimatedTripMinutes);

        addTimelineEntry(at, "Ride started successfully");
    }

    public void changeDestination(
            Location newDrop,
            LocalDateTime at,
            int estimatedTripMinutes)
            throws InvalidRideStatusException {

        requireStatus(RideStatus.IN_PROGRESS);

        if (destinationChanged) {
            throw new IllegalStateException("Destination can only be changed once");
        }

        if (newDrop == null || at == null || estimatedTripMinutes < 1) {
            throw new IllegalArgumentException("Invalid destination details");
        }

        if (at.isBefore(expectedDropAt)) {
            throw new IllegalArgumentException("Destination cannot change before expected arrival");
        }

        actualDistanceKm += currentLocation.distanceTo(drop);

        currentLocation = drop;
        drop = newDrop;

        destinationChanged = true;
        expectedDropAt = at.plusMinutes(estimatedTripMinutes);

        addTimelineEntry(at, "Destination changed to " + newDrop);
    }

    public void endEarly(LocalDateTime at)
            throws InvalidRideStatusException {

        requireStatus(RideStatus.IN_PROGRESS);

        if (at == null || at.isBefore(tripStartedAt)) {
            throw new IllegalArgumentException("Invalid end time");
        }

        if (expectedDropAt != null && at.isBefore(expectedDropAt)) {
            throw new IllegalArgumentException("Trip cannot end before expected arrival");
        }

        actualDistanceKm += currentLocation.distanceTo(drop);

        currentLocation = drop;
        destinationReached = true;

        addTimelineEntry(at, "Trip ended at destination");
    }

    public void reachDestination(LocalDateTime at)
            throws InvalidRideStatusException {

        requireStatus(RideStatus.IN_PROGRESS);

        if (at == null || at.isBefore(expectedDropAt)) {
            throw new IllegalArgumentException("Cannot reach destination before expected time");
        }

        actualDistanceKm += currentLocation.distanceTo(drop);

        currentLocation = drop;
        destinationReached = true;

        addTimelineEntry(at, "Destination reached");
    }

    public void markPaymentPending(LocalDateTime at)
            throws InvalidRideStatusException {

        if (status != RideStatus.IN_PROGRESS
                && status != RideStatus.PAYMENT_PENDING) {
            throw new InvalidRideStatusException(
                    "Payment cannot be marked pending in the current ride status"
            );
        }

        if (!destinationReached) {
            throw new IllegalStateException("Trip must reach its destination first");
        }

        status = RideStatus.PAYMENT_PENDING;

        addTimelineEntry(at, "Payment pending");
    }

    public void complete(LocalDateTime at)
            throws InvalidRideStatusException {

        if (status != RideStatus.IN_PROGRESS
                && status != RideStatus.PAYMENT_PENDING) {
            throw new InvalidRideStatusException(
                    "Ride cannot be completed in the current status"
            );
        }

        if (!destinationReached) {
            throw new IllegalStateException("Destination has not been reached");
        }

        if (paid) {
            throw new IllegalStateException("Ride has already been paid");
        }

        if (at == null) {
            throw new IllegalArgumentException("Completion time cannot be null");
        }

        paid = true;
        status = RideStatus.COMPLETED;

        addTimelineEntry(at, "Ride completed and payment successful");
    }

    public void cancel(
            CancellationReason reason,
            CancellationReason.Party party,
            Money fee,
            LocalDateTime at)
            throws InvalidRideStatusException {

        if (status != RideStatus.REQUESTED
                && status != RideStatus.CAPTAIN_ASSIGNED
                && status != RideStatus.CAPTAIN_ARRIVED) {
            throw new InvalidRideStatusException(
                    "Ride cannot be cancelled in the current status"
            );
        }

        if (reason == null || party == null || fee == null || at == null) {
            throw new IllegalArgumentException("Cancellation details cannot be null");
        }

        if (fee.isGreaterThan(Money.zero()) && reason == CancellationReason.OTP_FAILED) {
            throw new IllegalArgumentException("OTP failure cannot have a cancellation fee");
        }

        this.cancellationFee = fee;
        this.status = RideStatus.CANCELLED;

        addTimelineEntry(at, "Ride cancelled: " + reason);
    }

    private void requireStatus(RideStatus expected)
            throws InvalidRideStatusException {

        if (status != expected) {
            throw new InvalidRideStatusException(
                    "Expected status " + expected + " but current status is " + status
            );
        }
    }

    private void addTimelineEntry(LocalDateTime at, String note) {
        timeline.add(new TimelineEntry(at, status, note));
    }

    public List<TimelineEntry> getTimeline() {
        return Collections.unmodifiableList(timeline);
    }

    public String timelineAsText() {

        StringBuilder result = new StringBuilder();

        for (TimelineEntry entry : timeline) {
            result.append(entry).append(System.lineSeparator());
        }

        return result.toString();
    }

    @Override
    public String toString() {
        return "Ride{" +
                "id='" + id + '\'' +
                ", customer=" + customer.getName() +
                ", status=" + status +
                ", distance=" + actualDistanceKm +
                '}';
    }

    public static final class TimelineEntry {

        private final LocalDateTime time;
        private final RideStatus status;
        private final String note;

        public TimelineEntry(
                LocalDateTime time,
                RideStatus status,
                String note) {

            this.time = time;
            this.status = status;
            this.note = note;
        }

        public LocalDateTime getTime() {
            return time;
        }

        public RideStatus getStatus() {
            return status;
        }

        public String getNote() {
            return note;
        }

        @Override
        public String toString() {
            return time + " | " + status + " | " + note;
        }
    }
}
