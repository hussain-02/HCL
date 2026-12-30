package com.hcl.day33;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hcl.day33.dto.StudentRequest;
import com.hcl.day33.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class StudentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private StudentRepository studentRepository;

    @BeforeEach
    void cleanDatabase() {
        studentRepository.deleteAll();
    }

    @Test
    void shouldCreateStudentSuccessfully() throws Exception {

        StudentRequest request = new StudentRequest(
                "Mohammed",
                "mohammed@example.com"
        );

        mockMvc.perform(post("/api/v1/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Mohammed"))
                .andExpect(jsonPath("$.email").value("mohammed@example.com"));
    }

    @Test
    void shouldReturnAllStudents() throws Exception {

        studentRepository.save(
                new com.hcl.day33.entity.Student(
                        "Student One",
                        "one@example.com"
                )
        );

        mockMvc.perform(get("/api/v1/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("Student One"));
    }

    @Test
    void shouldReturnStudentById() throws Exception {

        var saved = studentRepository.save(
                new com.hcl.day33.entity.Student(
                        "Student Two",
                        "two@example.com"
                )
        );

        mockMvc.perform(get("/api/v1/students/" + saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Student Two"));
    }

    @Test
    void shouldReturnNotFoundForUnknownStudent() throws Exception {

        mockMvc.perform(get("/api/v1/students/99999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value(
                        "Student not found with id: 99999"
                ));
    }

    @Test
    void shouldRejectInvalidStudentRequest() throws Exception {

        StudentRequest request = new StudentRequest(
                "",
                "not-an-email"
        );

        mockMvc.perform(post("/api/v1/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").exists())
                .andExpect(jsonPath("$.email").exists());
    }

    @Test
    void shouldRejectDuplicateEmail() throws Exception {

        StudentRequest request = new StudentRequest(
                "First Student",
                "duplicate@example.com"
        );

        mockMvc.perform(post("/api/v1/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/api/v1/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value(
                        "A student with this email already exists"
                ));
    }
}