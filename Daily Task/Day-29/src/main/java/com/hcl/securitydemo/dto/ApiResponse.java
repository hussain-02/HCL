
package com.hcl.securitydemo.dto;

public record ApiResponse<T>(
        String message,
        T data
) {
}
