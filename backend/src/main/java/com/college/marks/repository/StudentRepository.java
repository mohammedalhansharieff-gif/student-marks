package com.college.marks.repository;

import com.college.marks.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA repository.
 * JpaRepository gives us save / findAll / findById / deleteById for free -
 * the SQL is generated from the method names below. No boilerplate JDBC.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByUsn(String usn);

    boolean existsByUsn(String usn);

    /** Used by the frontend search box (name OR USN contains the keyword). */
    List<Student> findByNameContainingIgnoreCaseOrUsnContainingIgnoreCase(String name, String usn);

    List<Student> findByDepartment(String department);
}
