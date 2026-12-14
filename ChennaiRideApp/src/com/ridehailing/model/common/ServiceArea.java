
package com.ridehailing.model.common;

import java.time.LocalTime;

public final class ServiceArea {

    private static final double MIN_LATITUDE = 12.80;
    private static final double MAX_LATITUDE = 13.20;

    private static final double MIN_LONGITUDE = 80.00;
    private static final double MAX_LONGITUDE = 80.32;

    private static final double HOTSPOT_RADIUS_KM = 1.5;
    private static final double CONGESTION_RADIUS_KM = 3.0;

    private ServiceArea() {
        // Prevent object creation
    }

    public static boolean isInside(Location location) {
        if (location == null) {
            return false;
        }

        return location.getLatitude() >= MIN_LATITUDE
                && location.getLatitude() <= MAX_LATITUDE
                && location.getLongitude() >= MIN_LONGITUDE
                && location.getLongitude() <= MAX_LONGITUDE;
    }

    public static boolean isHotspot(Location location) {
        if (location == null) {
            return false;
        }

        return location.isWithin(
                    ChennaiPlaces.CHENNAI_CENTRAL,
                    HOTSPOT_RADIUS_KM)
                || location.isWithin(
                    ChennaiPlaces.KOYAMBEDU,
                    HOTSPOT_RADIUS_KM)
                || location.isWithin(
                    ChennaiPlaces.AIRPORT,
                    HOTSPOT_RADIUS_KM);
    }

    public static boolean isCongestionZone(Location location) {
        if (location == null) {
            return false;
        }

        return location.isWithin(
                    ChennaiPlaces.T_NAGAR,
                    CONGESTION_RADIUS_KM)
                || location.isWithin(
                    ChennaiPlaces.KOYAMBEDU,
                    CONGESTION_RADIUS_KM)
                || location.isWithin(
                    ChennaiPlaces.PERUNGUDI,
                    CONGESTION_RADIUS_KM)
                || location.isWithin(
                    ChennaiPlaces.SHOLINGANALLUR,
                    CONGESTION_RADIUS_KM);
    }

    public static boolean isPeakHour(LocalTime time) {
        if (time == null) {
            return false;
        }

        LocalTime morningStart = LocalTime.of(8, 0);
        LocalTime morningEnd = LocalTime.of(11, 0);

        LocalTime eveningStart = LocalTime.of(17, 0);
        LocalTime eveningEnd = LocalTime.of(21, 0);

        boolean morningPeak =
                !time.isBefore(morningStart)
                && time.isBefore(morningEnd);

        boolean eveningPeak =
                !time.isBefore(eveningStart)
                && time.isBefore(eveningEnd);

        return morningPeak || eveningPeak;
    }
}
