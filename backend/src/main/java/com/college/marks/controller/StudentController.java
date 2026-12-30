package com.college.marks.controller;

import com.college.marks.dto.MarksRequest;
import com.college.marks.dto.StatsResponse;
import com.college.marks.dto.StudentRequest;
import com.college.marks.model.Student;
import com.college.marks.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * REST API used by the HTML/JS frontend.
 * Base URL: http://localhost:8080/api/students
 *
 *   GET    /api/students                -> all students
 *   GET    /api/students/search?q=...   -> search by name or USN
 *   GET    /api/students/usn/{usn}      -> one student (for the marksheet)
 *   POST   /api/students                -> add student        (201 Created)
 *   PUT    /api/students/{id}           -> edit student
 *   DELETE /api/students/{id}           -> delete student
 *   POST   /api/students/{id}/marks     -> enter the 5 subject marks
 *   GET    /api/students/stats          -> dashboard numbers
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/search")
    public List<Student> searchStudents(@RequestParam String q) {
        return studentService.searchStudents(q);
    }

    @GetMapping("/stats")
    public StatsResponse getStats() {
        return studentService.getStats();
    }

    @GetMapping("/usn/{usn}")
    public Map<String, Object> getMarksheet(@PathVariable String usn) {
        Student s = studentService.getStudentByUsn(usn);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("student", s);
        m.put("total", s.calculateTotal());
        m.put("percentage", s.calculatePercentage());
        m.put("grade", studentService.getGrade(s));
        m.put("result", studentService.getStatus(s));
        return m;
    }

    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody StudentRequest request) {
        Student saved = studentService.addStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @Valid @RequestBody StudentRequest request) {
        return studentService.updateStudent(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok(Map.of("message", "Student deleted successfully"));
    }

    @PostMapping("/{id}/marks")
    public Map<String, Object> enterMarks(@PathVariable Long id, @Valid @RequestBody MarksRequest request) {
        Student s = studentService.enterMarks(id, request);
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("student", s);
        m.put("total", s.calculateTotal());
        m.put("percentage", s.calculatePercentage());
        m.put("grade", studentService.getGrade(s));
        m.put("result", studentService.getStatus(s));
        return m;
    }
}
