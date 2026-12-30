package com.hcl.studentapi.assignment10.adapter;

public class LegacySmsProvider {

    public void sendText(String recipient, String content) {
        System.out.println(
                "Legacy SMS provider sent message to " + recipient
        );
    }
}
