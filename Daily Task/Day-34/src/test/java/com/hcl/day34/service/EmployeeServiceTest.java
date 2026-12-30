package com.hcl.day34.service;

import com.hcl.day34.exception.InvalidEmployeeException;
import com.hcl.day34.model.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        employeeService = new EmployeeService();
    }

    @Test
    void shouldRegisterValidEmployee() {

        Employee employee = new Employee("Mohammed", 25);

        String result = employeeService.registerEmployee(employee);

        assertEquals(
                "Employee registered successfully: Mohammed",
                result
        );
    }

    @Test
    void shouldRejectNullEmployee() {

        InvalidEmployeeException exception = assertThrows(
                InvalidEmployeeException.class,
                () -> employeeService.registerEmployee(null)
        );

        assertEquals(
                "Employee details are required",
                exception.getMessage()
        );
    }

    @Test
    void shouldRejectNullEmployeeName() {

        Employee employee = new Employee(null, 25);

        assertThrows(
                InvalidEmployeeException.class,
                () -> employeeService.registerEmployee(employee)
        );
    }

    @Test
    void shouldRejectBlankEmployeeName() {

        Employee employee = new Employee("   ", 25);

        assertThrows(
                InvalidEmployeeException.class,
                () -> employeeService.registerEmployee(employee)
        );
    }

    @ParameterizedTest
    @CsvSource({
            "17",
            "61",
            "10",
            "75"
    })
    void shouldRejectEmployeeOutsideAllowedAgeRange(int age) {

        Employee employee = new Employee("Test Employee", age);

        assertThrows(
                InvalidEmployeeException.class,
                () -> employeeService.registerEmployee(employee)
        );
    }

    @ParameterizedTest
    @CsvSource({
            "18",
            "25",
            "40",
            "60"
    })
    void shouldRegisterEmployeeWithinAllowedAgeRange(int age) {

        Employee employee = new Employee("Valid Employee", age);

        String result = employeeService.registerEmployee(employee);

        assertTrue(result.contains("Valid Employee"));
    }

    @Test
    void shouldTrimEmployeeNameBeforeReturningResult() {

        Employee employee = new Employee("  Hussain  ", 25);

        String result = employeeService.registerEmployee(employee);

        assertEquals(
                "Employee registered successfully: Hussain",
                result
        );
    }
}