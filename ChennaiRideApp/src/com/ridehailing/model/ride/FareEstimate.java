
package com.ridehailing.model.ride;

import com.ridehailing.model.common.Money;

public final class FareEstimate {

    private final Money baseFare;
    private final Money distanceFare;
    private final Money timeFare;
    private final Money waitingCharge;
    private final Money surgeCharge;
    private final Money nightCharge;
    private final Money couponDiscount;
    private final Money previousFees;
    private final Money gst;
    private final Money totalFare;
    private final double surgeMultiplier;
    private final double estimatedDistanceKm;
    private final int estimatedDurationMinutes;

    public FareEstimate(
            Money baseFare,
            Money distanceFare,
            Money timeFare,
            Money waitingCharge,
            Money surgeCharge,
            Money nightCharge,
            Money couponDiscount,
            Money previousFees,
            Money gst,
            Money totalFare,
            double surgeMultiplier,
            double estimatedDistanceKm,
            int estimatedDurationMinutes) {

        if (baseFare == null || distanceFare == null || timeFare == null
                || waitingCharge == null || surgeCharge == null
                || nightCharge == null || couponDiscount == null
                || previousFees == null || gst == null || totalFare == null) {
            throw new IllegalArgumentException("Fare amounts cannot be null");
        }

        if (surgeMultiplier < 1.0 || surgeMultiplier > 2.0
                || estimatedDistanceKm < 0
                || estimatedDurationMinutes < 0) {
            throw new IllegalArgumentException("Invalid fare estimate values");
        }

        this.baseFare = baseFare;
        this.distanceFare = distanceFare;
        this.timeFare = timeFare;
        this.waitingCharge = waitingCharge;
        this.surgeCharge = surgeCharge;
        this.nightCharge = nightCharge;
        this.couponDiscount = couponDiscount;
        this.previousFees = previousFees;
        this.gst = gst;
        this.totalFare = totalFare;
        this.surgeMultiplier = surgeMultiplier;
        this.estimatedDistanceKm = estimatedDistanceKm;
        this.estimatedDurationMinutes = estimatedDurationMinutes;
    }

    public Money getBaseFare() {
        return baseFare;
    }

    public Money getDistanceFare() {
        return distanceFare;
    }

    public Money getTimeFare() {
        return timeFare;
    }

    public Money getWaitingCharge() {
        return waitingCharge;
    }

    public Money getSurgeCharge() {
        return surgeCharge;
    }

    public Money getNightCharge() {
        return nightCharge;
    }

    public Money getCouponDiscount() {
        return couponDiscount;
    }

    public Money getPreviousFees() {
        return previousFees;
    }

    public Money getGst() {
        return gst;
    }

    public Money getTotalFare() {
        return totalFare;
    }

    public double getSurgeMultiplier() {
        return surgeMultiplier;
    }

    public double getEstimatedDistanceKm() {
        return estimatedDistanceKm;
    }

    public int getEstimatedDurationMinutes() {
        return estimatedDurationMinutes;
    }

    public void display() {
        System.out.println("\n========== FARE ESTIMATE ==========");
        System.out.println("Base Fare       : " + baseFare);
        System.out.println("Distance Fare   : " + distanceFare);
        System.out.println("Time Fare       : " + timeFare);
        System.out.println("Waiting Charge  : " + waitingCharge);
        System.out.println("Surge Charge    : " + surgeCharge);
        System.out.println("Night Charge    : " + nightCharge);
        System.out.println("Coupon Discount : " + couponDiscount);
        System.out.println("Previous Fees   : " + previousFees);
        System.out.println("GST             : " + gst);
        System.out.println("-----------------------------------");
        System.out.println("TOTAL FARE      : " + totalFare);
        System.out.println("Surge Multiplier: " + surgeMultiplier);
        System.out.println("Distance        : " + estimatedDistanceKm + " km");
        System.out.println("Duration        : " + estimatedDurationMinutes + " minutes");
        System.out.println("===================================");
    }

    @Override
    public String toString() {
        return "FareEstimate{" +
                "totalFare=" + totalFare +
                ", distance=" + estimatedDistanceKm +
                ", duration=" + estimatedDurationMinutes +
                ", surgeMultiplier=" + surgeMultiplier +
                '}';
    }
}


