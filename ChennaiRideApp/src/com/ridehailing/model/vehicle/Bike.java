

package com.ridehailing.model.vehicle;

import com.ridehailing.model.common.Money;

public class Bike extends Vehicle {

    public Bike(String registrationNumber, String model) {
        super(registrationNumber, model);
    }

    public Bike(String registrationNumber, String model,
                String colour) {
        super(registrationNumber, model, colour);
    }

    @Override
    public String getType() {
        return "BIKE";
    }

    @Override
    protected Money getBaseFare() {
        return Money.of(15);
    }

    @Override
    protected Money getPerKmRate() {
        return Money.of(5);
    }

    @Override
    protected Money getPerMinuteRate() {
        return Money.of("0.50");
    }

    @Override
    protected Money getMinimumFare() {
        return Money.of(25);
    }

    @Override
    public int getSeatCapacity() {
        return 1;
    }

    @Override
    public double getAverageSpeedKmph() {
        return 35.0;
    }

    @Override
    public double getPeakSpeedKmph() {
        return 28.0;
    }
}
