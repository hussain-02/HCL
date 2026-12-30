package com.hcl.studentapi.assignment10.factory;

public class EmailNotification implements Notification {

    @Override
    public void send(String message) {
        System.out.println("Email notification: " + message);
    }
}
