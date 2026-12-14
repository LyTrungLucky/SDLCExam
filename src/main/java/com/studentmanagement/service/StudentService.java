// Purpose: Business logic for student management.
// Design: docs/02-design/01-ADRs/ADR-002-api-design.md
package com.studentmanagement.service;

import com.studentmanagement.dto.StudentDTO;
import com.studentmanagement.exception.InvalidDateException;
import com.studentmanagement.exception.StudentAlreadyExistsException;
import com.studentmanagement.exception.StudentNotFoundException;
import com.studentmanagement.model.GioiTinh;
import com.studentmanagement.model.Student;
import com.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(StudentDTO dto) {
        validateDateOfBirth(dto.getNgaySinh());

        if (studentRepository.existsByCccd(dto.getCccd())) {
            throw new StudentAlreadyExistsException(dto.getCccd());
        }

        Student student = new Student(
                dto.getHoTen(),
                dto.getNgaySinh(),
                dto.getCccd(),
                dto.getGioiTinh()
        );
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student updateStudent(Long id, StudentDTO dto) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        validateDateOfBirth(dto.getNgaySinh());

        // Check CCCD uniqueness: only if CCCD changed
        if (!dto.getCccd().equals(existing.getCccd())) {
            if (studentRepository.existsByCccd(dto.getCccd())) {
                throw new StudentAlreadyExistsException(dto.getCccd());
            }
        }

        existing.setHoTen(dto.getHoTen());
        existing.setNgaySinh(dto.getNgaySinh());
        existing.setCccd(dto.getCccd());
        existing.setGioiTinh(dto.getGioiTinh());

        return studentRepository.save(existing);
    }

    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepository.deleteById(id);
    }

    public List<Student> searchByName(String name) {
        return studentRepository.searchByName(name);
    }

    public List<Student> searchByCccd(String cccd) {
        return studentRepository.findByCccdContaining(cccd);
    }

    private void validateDateOfBirth(LocalDate ngaySinh) {
        if (ngaySinh != null && ngaySinh.isAfter(LocalDate.now())) {
            throw new InvalidDateException();
        }
    }
}
