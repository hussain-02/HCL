package com.hcl.studentapi.assignment10.adapter;

public interface SmsGateway {
    void sendSms(String phoneNumber, String message);
}
