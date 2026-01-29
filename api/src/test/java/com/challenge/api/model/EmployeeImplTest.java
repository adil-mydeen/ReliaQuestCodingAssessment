package com.challenge.api.model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EmployeeImplTest {

    private EmployeeImpl employee;
    private UUID testUuid;

    @BeforeEach
    void setUp() {
        testUuid = UUID.randomUUID();
        employee = new EmployeeImpl();
    }

    @Test
    void testDefaultConstructor() {
        assertNotNull(employee);
        assertNull(employee.getUuid());
        assertNull(employee.getFirstName());
        assertNull(employee.getLastName());
        assertNull(employee.getFullName());
        assertNull(employee.getSalary());
        assertNull(employee.getAge());
        assertNull(employee.getJobTitle());
        assertNull(employee.getEmail());
        assertNull(employee.getContractHireDate());
        assertNull(employee.getContractTerminationDate());
    }

    @Test
    void testMainConstructor() {
        EmployeeImpl emp = new EmployeeImpl(
                testUuid,
                "John",
                "Apple",
                60000,
                28,
                "Software Engineer",
                "john.apple@reliaquest.com",
                Instant.parse("2022-10-22T00:00:00Z"),
                Instant.parse("2025-10-22T00:00:00Z"));

        assertEquals(testUuid, emp.getUuid());
        assertEquals("John", emp.getFirstName());
        assertEquals("Apple", emp.getLastName());
        assertEquals("John Apple", emp.getFullName());
        assertEquals(60000, emp.getSalary());
        assertEquals(28, emp.getAge());
        assertEquals("Software Engineer", emp.getJobTitle());
        assertEquals("john.apple@reliaquest.com", emp.getEmail());
        assertEquals(Instant.parse("2022-10-22T00:00:00Z"), emp.getContractHireDate());
        assertEquals(Instant.parse("2025-10-22T00:00:00Z"), emp.getContractTerminationDate());
    }

    @Test
    void testGetAndSetUuid() {
        employee.setUuid(testUuid);
        assertEquals(testUuid, employee.getUuid());
    }

    @Test
    void testGetAndSetFirstName() {
        employee.setFirstName("Dan");
        assertEquals("Dan", employee.getFirstName());
    }

    @Test
    void testGetAndSetLastName() {
        employee.setLastName("Hutch");
        assertEquals("Hutch", employee.getLastName());
    }

    @Test
    void testGetAndSetFullName() {
        employee.setFullName("Dan Hutch");
        assertEquals("Dan Hutch", employee.getFullName());
    }

    @Test
    void testGetAndSetSalary() {
        employee.setSalary(100000);
        assertEquals(100000, employee.getSalary());
    }

    @Test
    void testGetAndSetAge() {
        employee.setAge(30);
        assertEquals(30, employee.getAge());
    }

    @Test
    void testGetAndSetJobTitle() {
        employee.setJobTitle("Senior Data Analyst");
        assertEquals("Senior Data Analyst", employee.getJobTitle());
    }

    @Test
    void testGetAndSetEmail() {
        employee.setEmail("dan.hutch@reliaquest.com");
        assertEquals("dan.hutch@reliaquest.com", employee.getEmail());
    }

    @Test
    void testGetAndSetContractHireDate() {
        Instant hireDate = Instant.parse("2023-01-15T00:00:00Z");
        employee.setContractHireDate(hireDate);
        assertEquals(hireDate, employee.getContractHireDate());
    }

    @Test
    void testGetAndSetContractTerminationDate() {
        Instant terminationDate = Instant.parse("2026-01-14T00:00:00Z");
        employee.setContractTerminationDate(terminationDate);
        assertEquals(terminationDate, employee.getContractTerminationDate());
    }

    @Test
    void testSetContractTerminationDateNull() {
        employee.setContractTerminationDate(null);
        assertNull(employee.getContractTerminationDate());
    }
}
