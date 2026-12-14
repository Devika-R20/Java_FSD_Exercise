
package com.ridehailing.model.vehicle;

import com.ridehailing.model.common.Money;

public class CabEconomy extends Cab {

    public CabEconomy(String registrationNumber, String model) {
        super(registrationNumber, model);
    }

    public CabEconomy(String registrationNumber, String model,
                      String colour) {
        super(registrationNumber, model, colour);
    }

    @Override
    public String getType() {
        return "CAB_ECONOMY";
    }

    @Override
    protected Money getBaseFare() {
        return Money.of(50);
    }

    @Override
    protected Money getPerKmRate() {
        return Money.of(14);
    }

    @Override
    protected Money getPerMinuteRate() {
        return Money.of("1.50");
    }

    @Override
    protected Money getMinimumFare() {
        return Money.of(80);
    }

    @Override
    public int getSeatCapacity() {
        return 4;
    }

    @Override
    public int getLuggageCapacity() {
        return 2;
    }
}
