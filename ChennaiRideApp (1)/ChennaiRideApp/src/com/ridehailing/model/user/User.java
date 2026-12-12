
package com.ridehailing.model.user;

import com.ridehailing.model.common.Location;
import java.util.Objects;

public abstract class User {

    private final String id;
    private final String name;
    private final String phone;

    private Location location;

    private int ratingCount;
    private int totalRating;

    protected User(String id, String name, String phone,
                   Location location) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("User ID cannot be empty");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (phone == null
                || !phone.matches("\\+91\\s\\d{5}\\s\\d{5}")) {
            throw new IllegalArgumentException(
                    "Invalid phone number. Expected: +91 98401 23456");
        }

        if (location == null) {
            throw new IllegalArgumentException("Location cannot be null");
        }

        this.id = id;
        this.name = name;
        this.phone = phone;
        this.location = location;

        this.ratingCount = 0;
        this.totalRating = 0;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public Location getLocation() {
        return location;
    }

    public int getRatingCount() {
        return ratingCount;
    }

    public int getTotalRating() {
        return totalRating;
    }

    public abstract String getRole();

    protected final void moveTo(Location newLocation) {
        if (newLocation == null) {
            throw new IllegalArgumentException(
                    "New location cannot be null");
        }

        this.location = newLocation;
    }

    public void receiveRating(int rating) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException(
                    "Rating must be between 1 and 5");
        }

        totalRating += rating;
        ratingCount++;
    }

    public double getAverageRating() {
        if (ratingCount == 0) {
            return 0.0;
        }

        return (double) totalRating / ratingCount;
    }

    @Override
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof User)) {
            return false;
        }

        User other = (User) obj;
        return id.equals(other.id);
    }

    @Override
    public final int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", role='" + getRole() + '\'' +
                ", averageRating=" + getAverageRating() +
                '}';
    }
}
