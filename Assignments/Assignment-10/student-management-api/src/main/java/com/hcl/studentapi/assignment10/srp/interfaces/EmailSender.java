package com.hcl.studentapi.assignment10.srp.interfaces;

import com.hcl.studentapi.assignment10.srp.StudentRequest;

public interface EmailSender {
    void sendWelcomeEmail(StudentRequest request);
}
