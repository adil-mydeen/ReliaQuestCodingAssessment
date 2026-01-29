package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;

/**
 * Service layer for managing Employee operations.
 * Uses mock data to simulate a persistence layer.
 */
@Service
public class EmployeeService {
    private final List<Employee> employees;

    public EmployeeService() {
        employees = new ArrayList<>();
        initializeMockData();
    }

    /**
     * Initializes the service with mock employee data.
     * Allows for the API to be tested without a real database.
     */
    private void initializeMockData() {
        employees.add(new EmployeeImpl(
                UUID.randomUUID(),
                "Bob",
                "Smith",
                90000,
                28,
                "Software Engineer",
                "bob.smith@reliaquest.com",
                Instant.parse("2019-05-14T00:00:00Z"),
                Instant.parse("2025-10-14T00:00:00Z")));
        employees.add(new EmployeeImpl(
                UUID.randomUUID(),
                "Jeff",
                "Johnny",
                85000,
                26,
                "Data Engineer",
                "jeff.johnny@reliaquest.com",
                Instant.parse("2024-03-22T00:00:00Z"),
                null));
        employees.add(new EmployeeImpl(
                UUID.randomUUID(),
                "Rick",
                "Woods",
                75000,
                25,
                "Data Analyst",
                "rick.woods@reliaquest.com",
                Instant.parse("2016-08-10T00:00:00Z"),
                null));
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public Optional<Employee> getEmployeeByUuid(UUID uuid) {
        return employees.stream()
                .filter(employee -> employee.getUuid().equals(uuid))
                .findFirst();
    }

    public Employee createEmployee(Employee employee) {
        employee.setUuid(UUID.randomUUID());
        employees.add(employee);
        return employee;
    }
}
