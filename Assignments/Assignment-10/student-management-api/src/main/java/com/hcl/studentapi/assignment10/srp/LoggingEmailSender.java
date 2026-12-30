package com.hcl.studentapi.assignment10.srp;

import com.hcl.studentapi.assignment10.srp.interfaces.EmailSender;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingEmailSender implements EmailSender {

    private static final Logger logger =
            LoggerFactory.getLogger(LoggingEmailSender.class);

    @Override
    public void sendWelcomeEmail(StudentRequest request) {
        logger.info("Welcome email notification requested");
    }
}
