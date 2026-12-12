
package com.ridehailing.model.ride;

import java.time.LocalDateTime;

public final class RideEvent {

    private final RideStatus status;
    private final String description;
    private final LocalDateTime timestamp;

    public RideEvent(RideStatus status, String description) {

        if (status == null) {
            throw new IllegalArgumentException(
                    "Ride status cannot be null");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException(
                    "Event description cannot be empty");
        }

        this.status = status;
        this.description = description;
        this.timestamp = LocalDateTime.now();
    }

    public RideStatus getStatus() {
        return status;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "RideEvent{" +
                "status=" + status +
                ", description='" + description + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
