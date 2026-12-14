
package com.ridehailing.service;

import com.ridehailing.model.common.Money;
import com.ridehailing.model.vehicle.Vehicle;

public class FareService {

    public Money calculateFare(
            Vehicle vehicle,
            double distanceKm,
            int durationMinutes) {

        if (vehicle == null) {
            throw new IllegalArgumentException(
                    "Vehicle cannot be null");
        }

        if (distanceKm < 0 || durationMinutes < 0) {
            throw new IllegalArgumentException(
                    "Distance and duration cannot be negative");
        }

        return vehicle.calculateBaseFare(
                distanceKm,
                durationMinutes
        );
    }

    public Money calculateSurgeFare(
            Money baseFare,
            double surgeMultiplier) {

        if (baseFare == null) {
            throw new IllegalArgumentException(
                    "Base fare cannot be null");
        }

        if (surgeMultiplier < 1.0 || surgeMultiplier > 2.0) {
            throw new IllegalArgumentException(
                    "Surge multiplier must be between 1.0 and 2.0");
        }

        return baseFare.times(surgeMultiplier);
    }

    public Money calculateWaitingCharge(int waitingMinutes) {

        if (waitingMinutes < 0) {
            throw new IllegalArgumentException(
                    "Waiting minutes cannot be negative");
        }

        int chargeableMinutes = Math.max(0, waitingMinutes - 3);

        return Money.of(chargeableMinutes);
    }
}
