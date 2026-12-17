package com.busreservation.bookingservice.controller;

import com.busreservation.bookingservice.constants.EndpointConstants;
import com.busreservation.bookingservice.constants.MessageConstants;
import com.busreservation.bookingservice.dto.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(EndpointConstants.BASE_URL)
public class BookingHealthController {

    @GetMapping(EndpointConstants.HEALTH)
    public ResponseEntity<ApiResponse<Map<String, String>>> healthCheck() {

        log.info("BookingHealthController :: healthCheck :: Init");

        Map<String, String> healthData = Map.of("service", "booking-service", "status", "UP", "port", "8083");

        ApiResponse<Map<String, String>> response = ApiResponse.success(MessageConstants.SERVICE_RUNNING, healthData);

        log.info("BookingHealthController :: healthCheck :: Ends");

        return ResponseEntity.ok(response);
    }
}
