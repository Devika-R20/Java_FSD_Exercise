
package com.ridehailing.model.common;

import java.util.Objects;

public final class Location {

    private final double latitude;
    private final double longitude;

    private static final double EARTH_RADIUS_KM = 6371.0;

    public Location(double latitude, double longitude) {

        if (latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException("Invalid latitude");
        }

        if (longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("Invalid longitude");
        }

        this.latitude = latitude;
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    // Calculate distance between two locations
    public double distanceTo(Location other) {

        double lat1 = Math.toRadians(latitude);
        double lat2 = Math.toRadians(other.latitude);

        double deltaLat = Math.toRadians(
            other.latitude - latitude
        );

        double deltaLon = Math.toRadians(
            other.longitude - longitude
        );

        double a = Math.sin(deltaLat / 2) * Math.sin(deltaLat / 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.sin(deltaLon / 2) * Math.sin(deltaLon / 2);

        double c = 2 * Math.atan2(
            Math.sqrt(a),
            Math.sqrt(1 - a)
        );

        return EARTH_RADIUS_KM * c;
    }

    // Check whether another location is within a given distance
    public boolean isWithin(Location other, double distanceKm) {

        if (distanceKm < 0) {
            throw new IllegalArgumentException(
                "Distance cannot be negative"
            );
        }

        return distanceTo(other) <= distanceKm;
    }

    // Check distance using coordinates
    public boolean isWithin(double distanceKm, Location other) {
        return isWithin(other, distanceKm);
    }

    // Find a point in the direction of another location
    public Location pointTowards(Location destination, double distanceKm) {

        if (distanceKm < 0) {
            throw new IllegalArgumentException(
                "Distance cannot be negative"
            );
        }

        double totalDistance = distanceTo(destination);

        if (totalDistance == 0) {
            return this;
        }

        double fraction = Math.min(
            distanceKm / totalDistance, 1.0
        );

        double newLatitude = latitude
                + (destination.latitude - latitude) * fraction;

        double newLongitude = longitude
                + (destination.longitude - longitude) * fraction;

        return new Location(newLatitude, newLongitude);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (!(obj instanceof Location)) return false;

        Location other = (Location) obj;

        return Double.compare(latitude, other.latitude) == 0
                && Double.compare(longitude, other.longitude) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(latitude, longitude);
    }

    @Override
    public String toString() {
        return "Location{" +
                "latitude=" + latitude +
                ", longitude=" + longitude +
                '}';
    }
}
