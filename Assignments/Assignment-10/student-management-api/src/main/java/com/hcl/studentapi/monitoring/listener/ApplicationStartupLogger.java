package com.hcl.studentapi.monitoring.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ApplicationStartupLogger {

    private static final Logger logger =
            LoggerFactory.getLogger(ApplicationStartupLogger.class);

    @EventListener(ApplicationReadyEvent.class)
    public void logApplicationStartup() {
        logger.info("Student Management API application started successfully");
        logger.info("Application is ready to receive requests");
    }
}
