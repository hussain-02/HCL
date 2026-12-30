package com.hcl.day37.service;

import io.micrometer.core.instrument.MeterRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MonitoringService {

    private static final Logger log =
            LoggerFactory.getLogger(MonitoringService.class);

    private final MeterRegistry meterRegistry;

    public MonitoringService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    public String checkStatus() {

        log.atInfo()
                .addKeyValue("operation", "checkStatus")
                .addKeyValue("component", "monitoring-service")
                .log("Monitoring check started");

        meterRegistry.counter("hcl.day37.requests").increment();

        log.atInfo()
                .addKeyValue("operation", "checkStatus")
                .addKeyValue("result", "success")
                .log("Monitoring check completed");

        return "Monitoring service is running";
    }

    public String simulateWarning() {

        log.atWarn()
                .addKeyValue("operation", "simulateWarning")
                .addKeyValue("reason", "demonstration")
                .log("Warning demonstration triggered");

        return "Warning log generated";
    }

    public String simulateError() {

        log.atError()
                .addKeyValue("operation", "simulateError")
                .addKeyValue("reason", "demonstration")
                .log("Error demonstration triggered");

        return "Error log generated";
    }
}