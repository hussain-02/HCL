package com.busreservation.tripservice.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Bus Reservation - Trip Service API",
                version = "v1",
                description = """
            API documentation for the Bus Reservation Trip Service.

            Manages Stops, Routes, Route Stops, Buses, Seats,
            Trips, Trip Stops and Trip Search.
            """,
                contact = @Contact(
                        name = "Bus Reservation Backend Team"
                )
        ),
        servers = {
                @Server(
                        url = "http://localhost:8082",
                        description = "Local Trip Service"
                )
        }
)
public class OpenApiConfig {
}
