 
package com.ridehailing.model.vehicle;

import com.ridehailing.model.common.Money;

public class Auto extends Vehicle {

    public Auto(String registrationNumber, String model) {
        super(registrationNumber, model);
    }

    public Auto(String registrationNumber, String model,
                String colour) {
        super(registrationNumber, model, colour);
    }

    @Override
    public String getType() {
        return "AUTO";
    }

    @Override
    protected Money getBaseFare() {
        return Money.of(25);
    }

    @Override
    protected Money getPerKmRate() {
        return Money.of(11);
    }

    @Override
    protected Money getPerMinuteRate() {
        return Money.of(1);
    }

    @Override
    protected Money getMinimumFare() {
        return Money.of(35);
    }

    @Override
    public int getSeatCapacity() {
        return 3;
    }

    @Override
    public double getAverageSpeedKmph() {
        return 30.0;
    }

    @Override
    public double getPeakSpeedKmph() {
        return 22.0;
    }
}
