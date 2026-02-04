package com.challenge.api.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testGetAllEmployees_Empty() throws Exception {
        mockMvc.perform(get("/api/v1/employee"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    public void testCreateEmployee() throws Exception {
        String json =
                """
            {
                "firstName": "John",
                "lastName": "Smith",
                "email": "john@test.com",
                "salary": 75000,
                "age": 25,
                "jobTitle": "Analyst"
            }
            """;

        mockMvc.perform(post("/api/v1/employee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Smith"))
                .andExpect(jsonPath("$.email").value("john@test.com"))
                .andExpect(jsonPath("$.salary").value(75000))
                .andExpect(jsonPath("$.age").value(25))
                .andExpect(jsonPath("$.jobTitle").value("Analyst"))
                .andExpect(jsonPath("$.uuid").exists())
                .andExpect(jsonPath("$.contractHireDate").exists())
                .andExpect(jsonPath("$.contractTerminationDate").doesNotExist())
                .andExpect(jsonPath("$.fullName").value("John Smith"));
    }

    @Test
    public void testGetEmployeeByUuid_NotFound() throws Exception {
        String fakeUuid = "550e8400-e29b-41d4-a716-446655440000";

        mockMvc.perform(get("/api/v1/employee/" + fakeUuid)).andExpect(status().isNotFound());
    }

    @Test
    public void testCreateAndRetrieveEmployeeByUuid() throws Exception {
        // Step 1: Create an employee
        String createJson =
                """
            {
                "firstName": "Alice",
                "lastName": "Johnson",
                "email": "alice@test.com",
                "salary": 80000,
                "age": 28,
                "jobTitle": "Software Engineer"
            }
            """;

        String createResponse = mockMvc.perform(post("/api/v1/employee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createJson))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        // Step 2: Extract UUID from response
        JsonNode responseJson = objectMapper.readTree(createResponse);
        String uuid = responseJson.get("uuid").asText();

        // Step 3: Retrieve that employee by UUID
        mockMvc.perform(get("/api/v1/employee/" + uuid))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.uuid").value(uuid))
                .andExpect(jsonPath("$.firstName").value("Alice"))
                .andExpect(jsonPath("$.lastName").value("Johnson"))
                .andExpect(jsonPath("$.fullName").value("Alice Johnson"));
    }

    @Test
    public void testCreateMultipleEmployees_GetAll() throws Exception {
        // Create employee 1
        String employee1 =
                """
            {
                "firstName": "Bob",
                "lastName": "Williams",
                "email": "bob@test.com",
                "salary": 90000,
                "age": 32,
                "jobTitle": "Senior Developer"
            }
            """;

        mockMvc.perform(post("/api/v1/employee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(employee1))
                .andExpect(status().isOk());

        // Create employee 2
        String employee2 =
                """
            {
                "firstName": "Carol",
                "lastName": "Davis",
                "email": "carol@test.com",
                "salary": 95000,
                "age": 30,
                "jobTitle": "Tech Lead"
            }
            """;

        mockMvc.perform(post("/api/v1/employee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(employee2))
                .andExpect(status().isOk());

        // Get all employees - should have 2
        mockMvc.perform(get("/api/v1/employee"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].firstName").value("Bob"))
                .andExpect(jsonPath("$[1].firstName").value("Carol"));
    }
}
