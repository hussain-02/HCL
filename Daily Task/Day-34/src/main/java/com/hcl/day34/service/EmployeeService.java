package com.hcl.day34.service;

import com.hcl.day34.exception.InvalidEmployeeException;
import com.hcl.day34.model.Employee;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(EmployeeService.class);

    private static final int MINIMUM_EMPLOYEE_AGE = 18;
    private static final int MAXIMUM_EMPLOYEE_AGE = 60;

    public String registerEmployee(Employee employee) {

        LOGGER.info("registerEmployee :: Init");

        validateEmployee(employee);

        String result = "Employee registered successfully: "
                + employee.name().trim();

        LOGGER.info("registerEmployee :: Ends :: Employee registered");

        return result;
    }

    private void validateEmployee(Employee employee) {

        if (employee == null) {
            LOGGER.warn("validateEmployee :: Employee request is null");
            throw new InvalidEmployeeException(
                    "Employee details are required"
            );
        }

        if (employee.name() == null || employee.name().isBlank()) {
            LOGGER.warn("validateEmployee :: Employee name is missing");
            throw new InvalidEmployeeException(
                    "Employee name is required"
            );
        }

        if (employee.age() < MINIMUM_EMPLOYEE_AGE
                || employee.age() > MAXIMUM_EMPLOYEE_AGE) {

            LOGGER.warn("validateEmployee :: Employee age is outside allowed range");

            throw new InvalidEmployeeException(
                    "Employee age must be between "
                            + MINIMUM_EMPLOYEE_AGE
                            + " and "
                            + MAXIMUM_EMPLOYEE_AGE
            );
        }
    }
}