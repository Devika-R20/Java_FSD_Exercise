
package com.ridehailing.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.ridehailing.notification.Notifier;

public class NotificationService {

    private final List<Notifier> notifiers;

    public NotificationService() {
        this.notifiers = new ArrayList<>();
    }

    public void addNotifier(Notifier notifier) {

        if (notifier == null) {
            throw new IllegalArgumentException("Notifier cannot be null");
        }

        if (!notifiers.contains(notifier)) {
            notifiers.add(notifier);
        }
    }

    public void removeNotifier(Notifier notifier) {
        notifiers.remove(notifier);
    }

    public void notifyAllChannels(
            String recipient,
            String message,
            String eventType) {

        if (recipient == null || recipient.isBlank()) {
            throw new IllegalArgumentException("Recipient cannot be empty");
        }

        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("Message cannot be empty");
        }

        if (eventType == null || eventType.isBlank()) {
            throw new IllegalArgumentException("Event type cannot be empty");
        }

        for (Notifier notifier : notifiers) {
            notifier.send(recipient, message, eventType);
        }
    }

    public List<Notifier> getNotifiers() {
        return Collections.unmodifiableList(notifiers);
    }

    public int getNotifierCount() {
        return notifiers.size();
    }

    public boolean hasNotifiers() {
        return !notifiers.isEmpty();
    }

    public void clearNotifiers() {
        notifiers.clear();
    }
}
