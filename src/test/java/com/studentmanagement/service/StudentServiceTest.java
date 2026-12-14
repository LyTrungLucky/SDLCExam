// Purpose: Unit tests for StudentService.
// Covers: com/studentmanagement/service/StudentService.java
package com.studentmanagement.service;

import com.studentmanagement.dto.StudentDTO;
import com.studentmanagement.exception.InvalidDateException;
import com.studentmanagement.exception.StudentAlreadyExistsException;
import com.studentmanagement.exception.StudentNotFoundException;
import com.studentmanagement.model.GioiTinh;
import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    private StudentDTO validDTO;
    private Student validStudent;

    @BeforeEach
    void setUp() {
        validDTO = new StudentDTO(
                "Nguyen Van An",
                LocalDate.of(2000, 1, 15),
                "001234567890",
                GioiTinh.NAM
        );

        validStudent = new Student(
                "Nguyen Van An",
                LocalDate.of(2000, 1, 15),
                "001234567890",
                GioiTinh.NAM
        );
        validStudent.setId(1L);
    }

    // AC-0001-1: Create student with valid data
    @Test
    void createStudent_validData_returnsStudent() {
        when(studentRepository.existsByCccd("001234567890")).thenReturn(false);
        when(studentRepository.save(any(Student.class))).thenReturn(validStudent);

        Student result = studentService.createStudent(validDTO);

        assertNotNull(result);
        assertEquals("Nguyen Van An", result.getHoTen());
        assertEquals("001234567890", result.getCccd());
        verify(studentRepository).save(any(Student.class));
    }

    // AC-0001-2: CCCD already exists
    @Test
    void createStudent_duplicateCccd_throwsException() {
        when(studentRepository.existsByCccd("001234567890")).thenReturn(true);

        assertThrows(StudentAlreadyExistsException.class,
                () -> studentService.createStudent(validDTO));

        verify(studentRepository, never()).save(any(Student.class));
    }

    // AC-0001-4: Date of birth in the future
    @Test
    void createStudent_futureDateOfBirth_throwsException() {
        StudentDTO futureDTO = new StudentDTO(
                "Nguyen Van An",
                LocalDate.now().plusDays(1),
                "001234567890",
                GioiTinh.NAM
        );

        assertThrows(InvalidDateException.class,
                () -> studentService.createStudent(futureDTO));

        verify(studentRepository, never()).save(any(Student.class));
    }

    // AC-0002-1: Get all students
    @Test
    void getAllStudents_returnsList() {
        when(studentRepository.findAll()).thenReturn(Arrays.asList(validStudent));

        List<Student> result = studentService.getAllStudents();

        assertEquals(1, result.size());
        assertEquals("Nguyen Van An", result.get(0).getHoTen());
    }

    // AC-0003-1: Get student by id - found
    @Test
    void getStudentById_found_returnsStudent() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(validStudent));

        Student result = studentService.getStudentById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    // AC-0003-1: Get student by id - not found
    @Test
    void getStudentById_notFound_throwsException() {
        when(studentRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class,
                () -> studentService.getStudentById(999L));
    }

    // AC-0004-1: Update student
    @Test
    void updateStudent_validData_returnsUpdatedStudent() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(validStudent));
        when(studentRepository.save(any(Student.class))).thenReturn(validStudent);

        StudentDTO updateDTO = new StudentDTO(
                "Nguyen Van Binh",
                LocalDate.of(2001, 5, 20),
                "001234567890",
                GioiTinh.NU
        );

        Student result = studentService.updateStudent(1L, updateDTO);

        assertNotNull(result);
        verify(studentRepository).save(any(Student.class));
    }

    // AC-0004-1: Update student - not found
    @Test
    void updateStudent_notFound_throwsException() {
        when(studentRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class,
                () -> studentService.updateStudent(999L, validDTO));
    }

    // AC-0005-1: Delete student
    @Test
    void deleteStudent_exists_deletesSuccessfully() {
        when(studentRepository.existsById(1L)).thenReturn(true);

        studentService.deleteStudent(1L);

        verify(studentRepository).deleteById(1L);
    }

    // AC-0005-1: Delete student - not found
    @Test
    void deleteStudent_notFound_throwsException() {
        when(studentRepository.existsById(999L)).thenReturn(false);

        assertThrows(StudentNotFoundException.class,
                () -> studentService.deleteStudent(999L));
    }

    // AC-0006-1: Search by name
    @Test
    void searchByName_returnsMatchingStudents() {
        when(studentRepository.searchByName("Nguyen")).thenReturn(Arrays.asList(validStudent));

        List<Student> result = studentService.searchByName("Nguyen");

        assertEquals(1, result.size());
    }

    // AC-0007-1: Search by CCCD
    @Test
    void searchByCccd_returnsMatchingStudents() {
        when(studentRepository.findByCccdContaining("001234")).thenReturn(Arrays.asList(validStudent));

        List<Student> result = studentService.searchByCccd("001234");

        assertEquals(1, result.size());
    }
}
