
package com.ridehailing.service;

import com.ridehailing.model.user.Captain;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MatchingService {

    private final List<Captain> captains;

    public MatchingService() {
        this.captains = new ArrayList<>();
    }

    public void addCaptain(Captain captain) {

        if (captain == null) {
            throw new IllegalArgumentException(
                    "Captain cannot be null");
        }

        if (captains.contains(captain)) {
            throw new IllegalStateException(
                    "Captain already exists");
        }

        captains.add(captain);
    }

    public List<Captain> getAllCaptains() {
        return Collections.unmodifiableList(captains);
    }

    public int getTotalCaptains() {
        return captains.size();
    }

    public boolean containsCaptain(Captain captain) {
        return captains.contains(captain);
    }
}
