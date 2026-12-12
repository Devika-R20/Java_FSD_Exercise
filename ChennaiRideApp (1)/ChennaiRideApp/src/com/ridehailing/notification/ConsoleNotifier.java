
package com.ridehailing.notification;

public class ConsoleNotifier implements Notifier {

    @Override
    public void send(
            String recipient,
            String message,
            String eventType) {

        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException(
                    "Recipient cannot be empty");
        }

        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException(
                    "Message cannot be empty");
        }

        System.out.println("\n========== CONSOLE NOTIFICATION ==========");
        System.out.println("Recipient : " + recipient);
        System.out.println("Event     : " + eventType);
        System.out.println("Message   : " + message);
        System.out.println("==========================================");
    }
}
