package com.hcl.studentapi.assignment10.factory;

public class NotificationFactory {

    private NotificationFactory() {
    }

    public static Notification createNotification(String type) {

        if (type == null) {
            throw new IllegalArgumentException("Notification type is required");
        }

        return switch (type.toUpperCase()) {
            case "EMAIL" -> new EmailNotification();
            case "SMS" -> new SmsNotification();
            default -> throw new IllegalArgumentException(
                    "Unsupported notification type: " + type
            );
        };
    }
}
