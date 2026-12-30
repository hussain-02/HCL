package com.hcl.studentapi.assignment10;

import com.hcl.studentapi.assignment10.adapter.LegacySmsProvider;
import com.hcl.studentapi.assignment10.adapter.SmsGateway;
import com.hcl.studentapi.assignment10.adapter.SmsProviderAdapter;
import com.hcl.studentapi.assignment10.builder.StudentReport;
import com.hcl.studentapi.assignment10.factory.Notification;
import com.hcl.studentapi.assignment10.factory.NotificationFactory;
import com.hcl.studentapi.assignment10.repository.Product;
import com.hcl.studentapi.assignment10.repository.ProductService;
import com.hcl.studentapi.assignment10.srp.StudentRegistrationService;
import com.hcl.studentapi.assignment10.srp.StudentRequest;
import com.hcl.studentapi.assignment10.strategy.DiscountService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class Assignment10Runner implements ApplicationRunner {

    private static final Logger logger =
            LoggerFactory.getLogger(Assignment10Runner.class);

    private final StudentRegistrationService registrationService;
    private final DiscountService discountService;
    private final ProductService productService;

    public Assignment10Runner(
            StudentRegistrationService registrationService,
            DiscountService discountService,
            ProductService productService
    ) {
        this.registrationService = registrationService;
        this.discountService = discountService;
        this.productService = productService;
    }

    @Override
    public void run(ApplicationArguments args) {

        logger.info("Assignment 10 design pattern demonstration started");

        // SRP demonstration
        registrationService.register(
                new StudentRequest("Demo Student", "demo@example.com")
        );

        // Strategy demonstration - regular discount is injected
        double discount = discountService.getDiscount(1000);
        logger.info("Regular customer discount: {}", discount);

        // Factory demonstration
        Notification notification =
                NotificationFactory.createNotification("EMAIL");
        notification.send("Your registration is complete");

        // Adapter demonstration
        SmsGateway smsGateway =
                new SmsProviderAdapter(new LegacySmsProvider());
        smsGateway.sendSms("0000000000", "Demonstration message");

        // Repository demonstration
        productService.save(new Product(1L, "Laptop", 50000));
        logger.info(
                "Product found: {}",
                productService.findById(1L).isPresent()
        );

        // Builder demonstration
        StudentReport report = new StudentReport.Builder(
                "Demo Student", "ECE"
        )
                .percentage(85.5)
                .remarks("Good performance")
                .build();

        logger.info(
                "Student report created for department: {}",
                report.getDepartment()
        );

        logger.info("Assignment 10 demonstration completed");
    }
}
