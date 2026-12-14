
package com.ridehailing.model.vehicle;

public abstract class Cab extends Vehicle {

    protected Cab(String registrationNumber, String model) {
        super(registrationNumber, model);
    }

    protected Cab(String registrationNumber, String model,
                  String colour) {
        super(registrationNumber, model, colour);
    }

    public final boolean hasAirConditioning() {
        return true;
    }

    public abstract int getLuggageCapacity();

    @Override
    public double getAverageSpeedKmph() {
        return 40.0;
    }

    @Override
    public double getPeakSpeedKmph() {
        return 32.0;
    }
}

