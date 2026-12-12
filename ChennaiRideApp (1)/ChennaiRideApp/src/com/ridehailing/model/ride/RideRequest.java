
package com.ridehailing.model.ride;

import com.ridehailing.model.common.Location;
import com.ridehailing.model.user.Customer;
import com.ridehailing.model.vehicle.VehicleType;
import java.time.LocalDateTime;

public final class RideRequest {

    private final Customer customer;
    private final Location pickup;
    private final Location destination;
    private final VehicleType vehicleType;
    private final int passengerCount;
    private final LocalDateTime requestedAt;
    private final String couponCode;

    public RideRequest(
            Customer customer,
            Location pickup,
            Location destination,
            VehicleType vehicleType,
            int passengerCount,
            LocalDateTime requestedAt) {

        this(customer, pickup, destination, vehicleType,
                passengerCount, requestedAt, null);
    }

    public RideRequest(
            Customer customer,
            Location pickup,
            Location destination,
            VehicleType vehicleType,
            int passengerCount,
            LocalDateTime requestedAt,
            String couponCode) {

        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null");
        }

        if (pickup == null || destination == null) {
            throw new IllegalArgumentException("Pickup and destination cannot be null");
        }

        if (vehicleType == null) {
            throw new IllegalArgumentException("Vehicle type cannot be null");
        }

        if (passengerCount < 1 || passengerCount > vehicleType.getSeatCapacity()) {
            throw new IllegalArgumentException("Invalid passenger count");
        }

        if (requestedAt == null) {
            throw new IllegalArgumentException("Request time cannot be null");
        }

        if (pickup.distanceTo(destination) < 0.5) {
            throw new IllegalArgumentException("Ride distance must be at least 0.5 km");
        }

        if (pickup.distanceTo(destination) > 60) {
            throw new IllegalArgumentException("Ride distance cannot exceed 60 km");
        }

        this.customer = customer;
        this.pickup = pickup;
        this.destination = destination;
        this.vehicleType = vehicleType;
        this.passengerCount = passengerCount;
        this.requestedAt = requestedAt;
        this.couponCode = couponCode;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Location getPickup() {
        return pickup;
    }

    public Location getDestination() {
        return destination;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }

    public String getCouponCode() {
        return couponCode;
    }

    public double getDistanceKm() {
        return pickup.distanceTo(destination);
    }

    @Override
    public String toString() {
        return "RideRequest{" +
                "customer=" + customer.getName() +
                ", pickup=" + pickup +
                ", destination=" + destination +
                ", vehicleType=" + vehicleType +
                ", passengerCount=" + passengerCount +
                ", distance=" + getDistanceKm() +
                ", requestedAt=" + requestedAt +
                ", couponCode='" + couponCode + '\'' +
                '}';
    }
}
