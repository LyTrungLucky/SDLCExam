// Purpose: JPA repository for Student entity.
// Design: docs/02-design/01-ADRs/ADR-002-api-design.md
package com.studentmanagement.repository;

import com.studentmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByCccd(String cccd);

    boolean existsByCccd(String cccd);

    @Query("SELECT s FROM Student s WHERE LOWER(s.hoTen) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Student> searchByName(@Param("name") String name);

    List<Student> findByCccdContaining(String cccd);
}
