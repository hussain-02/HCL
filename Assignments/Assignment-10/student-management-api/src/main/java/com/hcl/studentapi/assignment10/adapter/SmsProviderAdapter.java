package com.hcl.studentapi.assignment10.adapter;

public class SmsProviderAdapter implements SmsGateway {

    private final LegacySmsProvider legacySmsProvider;

    public SmsProviderAdapter(LegacySmsProvider legacySmsProvider) {
        this.legacySmsProvider = legacySmsProvider;
    }

    @Override
    public void sendSms(String phoneNumber, String message) {
        legacySmsProvider.sendText(phoneNumber, message);
    }
}
