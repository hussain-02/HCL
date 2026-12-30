package com.hcl.studentapi.assignment10.srp;

import com.hcl.studentapi.assignment10.srp.interfaces.StudentValidator;
import org.springframework.stereotype.Component;

public class DefaultStudentValidator implements StudentValidator {

    @Override
    public void validate(StudentRequest request) {

        if (request == null) {
            throw new IllegalArgumentException("Student request cannot be null");
        }

        if (request.name() == null || request.name().isBlank()) {
            throw new IllegalArgumentException("Student name is required");
        }

        if (request.email() == null ||
                !request.email().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Valid email is required");
        }
    }
}
