

package com.ridehailing.service;

import com.ridehailing.model.ride.Ride;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RideService {

    private final List<Ride> rides;

    public RideService() {
        this.rides = new ArrayList<>();
    }

    public void addRide(Ride ride) {

        if (ride == null) {
            throw new IllegalArgumentException(
                    "Ride cannot be null");
        }

        if (rides.contains(ride)) {
            throw new IllegalStateException(
                    "Ride already exists");
        }

        rides.add(ride);
    }

    public List<Ride> getAllRides() {
        return Collections.unmodifiableList(rides);
    }

    public int getTotalRides() {
        return rides.size();
    }

    public boolean containsRide(Ride ride) {
        return rides.contains(ride);
    }
}
