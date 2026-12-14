
package com.ridehailing.model.vehicle;

public enum VehicleType {

    BIKE("Bike", 1, 20, 25),
    AUTO("Auto", 3, 30, 30),
    CAB_ECONOMY("Cab Economy", 4, 30, 40),
    CAB_PREMIUM("Cab Premium", 6, 30, 50);

    private final String displayName;
    private final int seatCapacity;
    private final double lateCancellationFee;
    private final double noShowFee;

    VehicleType(String displayName, int seatCapacity,
                double lateCancellationFee, double noShowFee) {

        this.displayName = displayName;
        this.seatCapacity = seatCapacity;
        this.lateCancellationFee = lateCancellationFee;
        this.noShowFee = noShowFee;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getSeatCapacity() {
        return seatCapacity;
    }

    public double getLateCancellationFee() {
        return lateCancellationFee;
    }

    public double getNoShowFee() {
        return noShowFee;
    }

    public boolean canCarry(int passengerCount) {
        return passengerCount > 0
                && passengerCount <= seatCapacity;
    }
}
