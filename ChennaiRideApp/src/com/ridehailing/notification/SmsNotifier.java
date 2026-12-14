
package com.ridehailing.notification;

import java.util.Set;

public class SmsNotifier implements Notifier {

    private static final Set<String> IMPORTANT_EVENTS = Set.of(
            "CAPTAIN_ASSIGNED",
            "CAPTAIN_ARRIVED",
            "RIDE_STARTED",
            "RIDE_COMPLETED",
            "RIDE_CANCELLED",
            "PAYMENT_PENDING"
    );

    @Override
    public void send(String recipient, String message,
                     String eventType) {

        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException(
                    "Recipient cannot be empty");
        }

        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException(
                    "Message cannot be empty");
        }

        if (!IMPORTANT_EVENTS.contains(eventType)) {
            return;
        }

        System.out.println("========== SMS NOTIFICATION ==========");
        System.out.println("To      : " + recipient);
        System.out.println("Event   : " + eventType);
        System.out.println("Message : " + message);
        System.out.println("======================================");
    }
}
