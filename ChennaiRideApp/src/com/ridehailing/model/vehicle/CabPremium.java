
package com.ridehailing.model.vehicle;

import com.ridehailing.model.common.Money;

public class CabPremium extends Cab {

    public CabPremium(String registrationNumber, String model) {
        super(registrationNumber, model);
    }

    public CabPremium(String registrationNumber, String model,
                      String colour) {
        super(registrationNumber, model, colour);
    }

    @Override
    public String getType() {
        return "CAB_PREMIUM";
    }

    @Override
    protected Money getBaseFare() {
        return Money.of(80);
    }

    @Override
    protected Money getPerKmRate() {
        return Money.of(20);
    }

    @Override
    protected Money getPerMinuteRate() {
        return Money.of(2);
    }

    @Override
    protected Money getMinimumFare() {
        return Money.of(150);
    }

    @Override
    public int getSeatCapacity() {
        return 6;
    }

    @Override
    public int getLuggageCapacity() {
        return 4;
    }
}
