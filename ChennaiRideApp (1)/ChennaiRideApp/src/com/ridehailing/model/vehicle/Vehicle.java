
package com.ridehailing.model.vehicle;

import com.ridehailing.model.common.Money;
import java.util.Objects;

public abstract class Vehicle {

    private final String registrationNumber;
    private final String model;
    private final String colour;

    protected Vehicle(String registrationNumber, String model) {
        this(registrationNumber, model, "White");
    }

    protected Vehicle(String registrationNumber, String model,
                      String colour) {

        if (registrationNumber == null
                || !registrationNumber.matches(
                        "TN-\\d{2}-[A-Z]{1,2}-\\d{4}")) {
            throw new IllegalArgumentException(
                    "Invalid Tamil Nadu vehicle registration number");
        }

        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException(
                    "Vehicle model cannot be empty");
        }

        if (colour == null || colour.isBlank()) {
            throw new IllegalArgumentException(
                    "Vehicle colour cannot be empty");
        }

        this.registrationNumber = registrationNumber;
        this.model = model;
        this.colour = colour;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public final String getModel() {
        return model;
    }

    public final String getColour() {
        return colour;
    }

    public abstract String getType();

    protected abstract Money getBaseFare();

    protected abstract Money getPerKmRate();

    protected abstract Money getPerMinuteRate();

    protected abstract Money getMinimumFare();

    public abstract int getSeatCapacity();

    public abstract double getAverageSpeedKmph();

    public abstract double getPeakSpeedKmph();

    public final Money calculateBaseFare(double distanceKm,
                                         int durationMinutes) {

        if (distanceKm < 0 || durationMinutes < 0) {
            throw new IllegalArgumentException(
                    "Distance and duration cannot be negative");
        }

        Money distanceFare =
                getPerKmRate().times(distanceKm);

        Money timeFare =
                getPerMinuteRate().times(durationMinutes);

        Money total = getBaseFare()
                .plus(distanceFare)
                .plus(timeFare);

        if (total.isLessThan(getMinimumFare())) {
            return getMinimumFare();
        }

        return total;
    }

    public final int calculateTravelMinutes(double distanceKm,
                                            boolean peakHour,
                                            boolean congested) {

        if (distanceKm < 0) {
            throw new IllegalArgumentException(
                    "Distance cannot be negative");
        }

        double speed = peakHour
                ? getPeakSpeedKmph()
                : getAverageSpeedKmph();

        if (peakHour && congested) {
            speed *= 0.60;
        }

        if (speed <= 0) {
            throw new IllegalStateException(
                    "Vehicle speed must be positive");
        }

        double minutes = (distanceKm / speed) * 60.0;

        return Math.max(1, (int) Math.ceil(minutes));
    }

    @Override
    public final boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Vehicle)) {
            return false;
        }

        Vehicle other = (Vehicle) obj;

        return registrationNumber.equals(
                other.registrationNumber);
    }

    @Override
    public final int hashCode() {
        return Objects.hash(registrationNumber);
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "registrationNumber='" + registrationNumber + '\'' +
                ", model='" + model + '\'' +
                ", colour='" + colour + '\'' +
                ", type='" + getType() + '\'' +
                '}';
    }
}
