
package com.hussain.bus;

import com.hussain.bus.model.Circle;
import com.hussain.bus.model.Invoice;
import com.hussain.bus.model.Paid;
import com.hussain.bus.model.Pending;
import com.hussain.bus.model.Rectangle;
import com.hussain.bus.model.Shape;

import com.hussain.bus.service.InvoiceService;
import com.hussain.bus.service.ShapeCalculator;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class BusReservationApp {

    public static void main(String[] args) {

        System.out.println(
                "\n========== JAVA 21 FEATURES =========="
        );

        // 1. Records
        System.out.println("\n1. RECORDS");

        var circle = new Circle(5);

        var rectangle = new Rectangle(4, 6);

        System.out.println(circle);
        System.out.println(rectangle);

        // 2. Sealed interfaces and pattern matching
        System.out.println("\n2. SEALED INTERFACES");

        ShapeCalculator shapeCalculator =
                new ShapeCalculator();

        List<Shape> shapes =
                List.of(circle, rectangle);

        for (var shape : shapes) {

            System.out.println(
                    shapeCalculator.describeShape(shape)
            );

            System.out.println(
                    "Area: "
                            + shapeCalculator.calculateArea(shape)
            );
        }

        // 3. Switch expressions and invoice processing
        System.out.println("\n3. INVOICE PROCESSING");

        InvoiceService invoiceService =
                new InvoiceService();

        var invoice = new Invoice(
                1001,
                "Hussain",
                "BUS",
                1000.00,
                new Paid()
        );

        System.out.println(
                invoiceService.generateInvoiceReport(invoice)
        );

        // 4. Immutable List
        System.out.println("\n4. IMMUTABLE COLLECTIONS");

        var routes = List.of(
                "Coimbatore",
                "Salem",
                "Bangalore"
        );

        System.out.println("Routes: " + routes);

        // 5. Immutable Set
        var cities = Set.of(
                "Chennai",
                "Coimbatore",
                "Salem"
        );

        System.out.println("Cities: " + cities);

        // 6. Immutable Map
        var busPrices = Map.of(
                "AC", 850,
                "NON_AC", 600,
                "SLEEPER", 1200
        );

        System.out.println("Bus prices: " + busPrices);

        // 7. Modern String methods
        System.out.println("\n5. STRING METHODS");

        var passengerName = "   Hussain   ";

        System.out.println(
                "Original: [" + passengerName + "]"
        );

        System.out.println(
                "Stripped: [" + passengerName.strip() + "]"
        );

        System.out.println(
                "Is blank: " + "   ".isBlank()
        );

        System.out.println(
                "Repeated: " + "BUS ".repeat(3)
        );

        // 8. Text block and lines()
        System.out.println("\n6. TEXT BLOCK AND LINES");

        var message = """
                Booking Confirmed
                Passenger: Hussain
                Status: PAID
                """;

        message.lines().forEach(System.out::println);

        // 9. Pattern matching for different statuses
        System.out.println("\n7. PAYMENT STATUS TEST");

        var pendingInvoice = new Invoice(
                1002,
                "Ahmed",
                "HOTEL",
                2000,
                new Pending()
        );

        System.out.println(
                invoiceService.generateInvoiceReport(
                        pendingInvoice
                )
        );

        System.out.println(
                "\nJava 21 practice completed."
        );
    }
}
