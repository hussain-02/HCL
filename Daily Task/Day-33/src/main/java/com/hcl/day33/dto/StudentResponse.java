package com.hcl.day33.dto;

public record StudentResponse(
        Long id,
        String name,
        String email
) {
}