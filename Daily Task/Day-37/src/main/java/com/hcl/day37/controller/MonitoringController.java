package com.hcl.day37.controller;

import com.hcl.day37.service.MonitoringService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/monitoring")
public class MonitoringController {

    private static final Logger log =
            LoggerFactory.getLogger(MonitoringController.class);

    private final MonitoringService monitoringService;

    public MonitoringController(MonitoringService monitoringService) {
        this.monitoringService = monitoringService;
    }

    @GetMapping("/status")
    public String status() {

        log.atInfo()
                .addKeyValue("endpoint", "/api/monitoring/status")
                .log("Status endpoint called");

        return monitoringService.checkStatus();
    }

    @GetMapping("/warning")
    public String warning() {
        return monitoringService.simulateWarning();
    }

    @GetMapping("/error")
    public String error() {
        return monitoringService.simulateError();
    }
}