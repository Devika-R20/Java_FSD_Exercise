
package com.ridehailing.model.ride;

import com.ridehailing.model.common.Money;
import java.time.LocalDateTime;

public final class FareReceipt {

    private final String receiptId;
    private final String rideId;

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

    private final LocalDateTime generatedAt;

    public FareReceipt(
            String receiptId,
            String rideId,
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
            LocalDateTime generatedAt) {

        if (receiptId == null || receiptId.isBlank()) {
            throw new IllegalArgumentException("Receipt ID cannot be empty");
        }

        if (rideId == null || rideId.isBlank()) {
            throw new IllegalArgumentException("Ride ID cannot be empty");
        }

        if (baseFare == null || distanceFare == null || timeFare == null
                || waitingCharge == null || surgeCharge == null
                || nightCharge == null || couponDiscount == null
                || previousFees == null || gst == null || totalFare == null) {
            throw new IllegalArgumentException("Fare amounts cannot be null");
        }

        if (generatedAt == null) {
            throw new IllegalArgumentException("Receipt time cannot be null");
        }

        this.receiptId = receiptId;
        this.rideId = rideId;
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
        this.generatedAt = generatedAt;
    }

    public String getReceiptId() {
        return receiptId;
    }

    public String getRideId() {
        return rideId;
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

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public void printReceipt() {

        System.out.println("\n========================================");
        System.out.println("             CHENNAI RIDE");
        System.out.println("               RECEIPT");
        System.out.println("========================================");

        System.out.println("Receipt ID       : " + receiptId);
        System.out.println("Ride ID          : " + rideId);
        System.out.println("Date             : " + generatedAt);

        System.out.println("----------------------------------------");
        System.out.println("Base Fare        : " + baseFare);
        System.out.println("Distance Fare    : " + distanceFare);
        System.out.println("Time Fare        : " + timeFare);
        System.out.println("Waiting Charge   : " + waitingCharge);
        System.out.println("Surge Charge     : " + surgeCharge);
        System.out.println("Night Charge     : " + nightCharge);
        System.out.println("Coupon Discount  : -" + couponDiscount);
        System.out.println("Previous Fees    : " + previousFees);
        System.out.println("GST              : " + gst);

        System.out.println("----------------------------------------");
        System.out.println("TOTAL AMOUNT     : " + totalFare);
        System.out.println("========================================");
        System.out.println("       Thank you for riding!");
        System.out.println("========================================");
    }

    @Override
    public String toString() {
        return "FareReceipt{" +
                "receiptId='" + receiptId + '\'' +
                ", rideId='" + rideId + '\'' +
                ", totalFare=" + totalFare +
                ", generatedAt=" + generatedAt +
                '}';
    }
}
