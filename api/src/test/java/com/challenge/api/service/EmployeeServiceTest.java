package com.challenge.api.service;

import static org.junit.jupiter.api.Assertions.*;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EmployeeServiceTest {

    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        employeeService = new EmployeeService();
    }

    @Test
    void testGetAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        assertNotNull(employees);
        assertEquals(3, employees.size());
    }

    @Test
    void testGetEmployeeByUuidExists() {
        List<Employee> allEmployees = employeeService.getAllEmployees();
        UUID uuid = allEmployees.get(0).getUuid();

        Optional<Employee> employee = employeeService.getEmployeeByUuid(uuid);
        assertTrue(employee.isPresent());
        assertEquals(uuid, employee.get().getUuid());
    }

    @Test
    void testGetEmployeeByUuidNotExists() {
        UUID randomUuid = UUID.randomUUID();
        Optional<Employee> employee = employeeService.getEmployeeByUuid(randomUuid);
        assertFalse(employee.isPresent());
    }

    @Test
    void testCreateEmployee() {
        EmployeeImpl newEmployee = new EmployeeImpl(
                null,
                "Alice",
                "Williams",
                70000,
                29,
                "Backend Engineer",
                "alice.williams@reliaquest.com",
                Instant.parse("2022-06-20T00:00:00Z"),
                null);

        Employee created = employeeService.createEmployee(newEmployee);

        assertNotNull(created.getUuid());
        assertEquals("Alice", created.getFirstName());
        assertEquals("Williams", created.getLastName());

        Optional<Employee> retrieved = employeeService.getEmployeeByUuid(created.getUuid());
        assertTrue(retrieved.isPresent());
    }

    @Test
    void testCreateMultipleEmployees() {
        int initialCount = employeeService.getAllEmployees().size();

        EmployeeImpl emp = new EmployeeImpl(
                null,
                "Edward",
                "Miller",
                95000,
                35,
                "Engineering Manager",
                "edward.miller@reliaquest.com",
                Instant.parse("2015-12-01T00:00:00Z"),
                null);
        employeeService.createEmployee(emp);

        int finalCount = employeeService.getAllEmployees().size();
        assertEquals(initialCount + 1, finalCount);
    }
}
