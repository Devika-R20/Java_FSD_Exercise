
package com.ridehailing.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.ridehailing.model.user.User;

public class RatingService {

    // Give a rating to a user.
    public void giveRating(User user, int rating) {

        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException(
                    "Rating must be between 1 and 5"
            );
        }

        user.receiveRating(rating);
    }

    // Get average rating.
    public double getAverageRating(User user) {

        if (user == null) {
            throw new IllegalArgumentException("User cannot be null");
        }

        return user.getAverageRating();
    }

    // Display leaderboard from highest rating to lowest.
    public List<User> getLeaderboard(List<User> users) {

        if (users == null) {
            throw new IllegalArgumentException("User list cannot be null");
        }

        List<User> leaderboard = new ArrayList<>(users);

        leaderboard.sort(
                Comparator.comparingDouble(User::getAverageRating)
                        .reversed()
        );

        return leaderboard;
    }

    // Print leaderboard.
    public void displayLeaderboard(List<User> users) {

        List<User> leaderboard = getLeaderboard(users);

        System.out.println("\n========== RATING LEADERBOARD ==========");

        int position = 1;

        for (User user : leaderboard) {

            System.out.println(
                    position + ". "
                    + user.getName()
                    + " | Rating: "
                    + String.format("%.2f", user.getAverageRating())
            );

            position++;
        }

        System.out.println("========================================");
    }
}

