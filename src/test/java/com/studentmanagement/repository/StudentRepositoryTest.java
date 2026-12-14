// Purpose: Repository integration tests using H2 in-memory database.
// Covers: com/studentmanagement/repository/StudentRepository.java
package com.studentmanagement.repository;

import com.studentmanagement.model.GioiTinh;
import com.studentmanagement.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    private Student createTestStudent(String hoTen, String cccd) {
        return new Student(hoTen, LocalDate.of(2000, 1, 15), cccd, GioiTinh.NAM);
    }

    @Test
    void findByCccd_found_returnsStudent() {
        studentRepository.save(createTestStudent("Nguyen Van An", "001234567890"));

        Optional<Student> result = studentRepository.findByCccd("001234567890");

        assertTrue(result.isPresent());
        assertEquals("Nguyen Van An", result.get().getHoTen());
    }

    @Test
    void findByCccd_notFound_returnsEmpty() {
        Optional<Student> result = studentRepository.findByCccd("000000000000");
        assertFalse(result.isPresent());
    }

    @Test
    void existsByCccd_exists_returnsTrue() {
        studentRepository.save(createTestStudent("Nguyen Van An", "001234567890"));

        assertTrue(studentRepository.existsByCccd("001234567890"));
    }

    @Test
    void existsByCccd_notExists_returnsFalse() {
        assertFalse(studentRepository.existsByCccd("000000000000"));
    }

    @Test
    void searchByName_partialMatch_returnsStudents() {
        studentRepository.save(createTestStudent("Nguyen Van An", "001234567890"));
        studentRepository.save(createTestStudent("Tran Thi Binh", "001234567891"));

        List<Student> result = studentRepository.searchByName("Nguyen");

        assertEquals(1, result.size());
        assertEquals("Nguyen Van An", result.get(0).getHoTen());
    }

    @Test
    void searchByName_caseInsensitive_returnsStudents() {
        studentRepository.save(createTestStudent("Nguyen Van An", "001234567890"));

        List<Student> result = studentRepository.searchByName("nguyen");

        assertEquals(1, result.size());
    }

    @Test
    void findByCccdContaining_partialMatch_returnsStudents() {
        studentRepository.save(createTestStudent("Nguyen Van An", "001234567890"));

        List<Student> result = studentRepository.findByCccdContaining("001234");

        assertEquals(1, result.size());
    }
}
