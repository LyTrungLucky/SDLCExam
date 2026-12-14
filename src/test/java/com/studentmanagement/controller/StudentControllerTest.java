// Purpose: Integration tests for StudentController using MockMvc.
// Covers: com/studentmanagement/controller/StudentController.java
package com.studentmanagement.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.studentmanagement.dto.StudentDTO;
import com.studentmanagement.model.GioiTinh;
import com.studentmanagement.model.Student;
import com.studentmanagement.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService studentService;

    @Autowired
    private ObjectMapper objectMapper;

    private StudentDTO createValidDTO() {
        return new StudentDTO(
                "Nguyen Van An",
                LocalDate.of(2000, 1, 15),
                "001234567890",
                GioiTinh.NAM
        );
    }

    private Student createValidStudent() {
        Student student = new Student(
                "Nguyen Van An",
                LocalDate.of(2000, 1, 15),
                "001234567890",
                GioiTinh.NAM
        );
        student.setId(1L);
        return student;
    }

    // AC-0001-1: POST /api/students with valid data returns 201
    @Test
    void createStudent_validData_returns201() throws Exception {
        StudentDTO dto = createValidDTO();
        Student student = createValidStudent();

        when(studentService.createStudent(any(StudentDTO.class))).thenReturn(student);

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.hoTen").value("Nguyen Van An"))
                .andExpect(jsonPath("$.cccd").value("001234567890"));
    }

    // AC-0001-3: POST /api/students with missing fields returns 400
    @Test
    void createStudent_missingFields_returns400() throws Exception {
        StudentDTO dto = new StudentDTO(); // all fields null

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }

    // AC-0001-3: POST /api/students with invalid CCCD format returns 400
    @Test
    void createStudent_invalidCccdFormat_returns400() throws Exception {
        StudentDTO dto = new StudentDTO(
                "Nguyen Van An",
                LocalDate.of(2000, 1, 15),
                "123", // invalid: not 12 digits
                GioiTinh.NAM
        );

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }

    // AC-0002-1: GET /api/students returns list
    @Test
    void getAllStudents_returnsList() throws Exception {
        Student student = createValidStudent();
        when(studentService.getAllStudents()).thenReturn(Arrays.asList(student));

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].hoTen").value("Nguyen Van An"));
    }

    // AC-0003-1: GET /api/students/{id} returns student
    @Test
    void getStudentById_found_returns200() throws Exception {
        Student student = createValidStudent();
        when(studentService.getStudentById(1L)).thenReturn(student);

        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.hoTen").value("Nguyen Van An"));
    }

    // AC-0003-1: GET /api/students/{id} not found returns 404
    @Test
    void getStudentById_notFound_returns404() throws Exception {
        when(studentService.getStudentById(999L))
                .thenThrow(new com.studentmanagement.exception.StudentNotFoundException(999L));

        mockMvc.perform(get("/api/students/999"))
                .andExpect(status().isNotFound());
    }

    // AC-0004-1: PUT /api/students/{id} returns updated student
    @Test
    void updateStudent_validData_returns200() throws Exception {
        StudentDTO dto = createValidDTO();
        Student student = createValidStudent();

        when(studentService.updateStudent(eq(1L), any(StudentDTO.class))).thenReturn(student);

        mockMvc.perform(put("/api/students/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.hoTen").value("Nguyen Van An"));
    }

    // AC-0005-1: DELETE /api/students/{id} returns 204
    @Test
    void deleteStudent_exists_returns204() throws Exception {
        mockMvc.perform(delete("/api/students/1"))
                .andExpect(status().isNoContent());
    }

    // AC-0005-1: DELETE /api/students/{id} not found returns 404
    @Test
    void deleteStudent_notFound_returns404() throws Exception {
        org.mockito.Mockito.doThrow(
                new com.studentmanagement.exception.StudentNotFoundException(999L))
                .when(studentService).deleteStudent(999L);

        mockMvc.perform(delete("/api/students/999"))
                .andExpect(status().isNotFound());
    }

    // AC-0006-1: GET /api/students/search?name= returns matching students
    @Test
    void searchByName_returnsMatchingStudents() throws Exception {
        Student student = createValidStudent();
        when(studentService.searchByName("Nguyen")).thenReturn(Arrays.asList(student));

        mockMvc.perform(get("/api/students/search").param("name", "Nguyen"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].hoTen").value("Nguyen Van An"));
    }

    // AC-0007-1: GET /api/students/search?cccd= returns matching students
    @Test
    void searchByCccd_returnsMatchingStudents() throws Exception {
        Student student = createValidStudent();
        when(studentService.searchByCccd("001234")).thenReturn(Arrays.asList(student));

        mockMvc.perform(get("/api/students/search").param("cccd", "001234"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].cccd").value("001234567890"));
    }
}
