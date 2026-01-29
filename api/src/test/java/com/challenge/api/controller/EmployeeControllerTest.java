package com.challenge.api.controller;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.challenge.api.model.EmployeeImpl;
import com.challenge.api.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    private UUID existingEmployeeUuid;

    @BeforeEach
    void setUp() {
        existingEmployeeUuid = employeeService.getAllEmployees().get(0).getUuid();
    }

    @Test
    void testGetAllEmployees() throws Exception {
        mockMvc.perform(get("/api/v1/employee/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(3))))
                .andExpect(jsonPath("$[0].uuid").exists())
                .andExpect(jsonPath("$[0].firstName").exists());
    }

    @Test
    void testGetEmployeeByUuidExists() throws Exception {
        mockMvc.perform(get("/api/v1/employee/{uuid}", existingEmployeeUuid))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").value(existingEmployeeUuid.toString()))
                .andExpect(jsonPath("$.firstName").exists());
    }

    @Test
    void testGetEmployeeByUuidNotFound() throws Exception {
        UUID nonExistentUuid = UUID.randomUUID();
        mockMvc.perform(get("/api/v1/employee/{uuid}", nonExistentUuid)).andExpect(status().isNotFound());
    }

    @Test
    void testCreateEmployee() throws Exception {
        EmployeeImpl newEmployee = new EmployeeImpl(
                null,
                "Charlie",
                "Wilson",
                95000,
                32,
                "Senior Developer",
                "charlie.wilson@reliaquest.com",
                Instant.parse("2018-05-26T00:00:00Z"),
                null);

        String jsonContent = objectMapper.writeValueAsString(newEmployee);

        MvcResult result = mockMvc.perform(post("/api/v1/employee/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonContent))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").exists())
                .andExpect(jsonPath("$.firstName").value("Charlie"))
                .andReturn();

        String responseBody = result.getResponse().getContentAsString();
        EmployeeImpl createdEmployee = objectMapper.readValue(responseBody, EmployeeImpl.class);
        assertTrue(employeeService.getEmployeeByUuid(createdEmployee.getUuid()).isPresent());
    }
}
