
package com.hcl.securitydemo.controller;

import com.hcl.securitydemo.dto.ApiResponse;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.access.prepost.PreAuthorize;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/buses")
public class BusController {

    // PUBLIC API
    @GetMapping
    public ResponseEntity<ApiResponse<String>> getAllBuses() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Buses retrieved successfully",
                        "BUS-101, BUS-102, BUS-103"
                )
        );
    }

    // ADMIN and OPERATOR
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'OPERATOR')")
    public ResponseEntity<ApiResponse<String>> createBus(
            @Valid @RequestBody CreateBusRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                "Bus created successfully",
                                request.busName()
                        )
                );
    }

    // ADMIN ONLY
    @DeleteMapping("/{busId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteBus(
            @PathVariable Long busId) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Bus deleted successfully",
                        "Bus ID: " + busId
                )
        );
    }

    public record CreateBusRequest(
            @NotBlank(message = "Bus name is required")
            String busName
    ) {
    }
}
