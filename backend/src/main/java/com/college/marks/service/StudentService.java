package com.college.marks.service;

import com.college.marks.dto.MarksRequest;
import com.college.marks.dto.StatsResponse;
import com.college.marks.dto.StudentRequest;
import com.college.marks.exception.ResourceNotFoundException;
import com.college.marks.model.Student;
import com.college.marks.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Business-logic layer. The controller only talks HTTP;
 * all rules (unique USN, marks entry, statistics) live here.
 */
@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final GradeCalculator gradingService;   // interface type -> Polymorphism

    public StudentService(StudentRepository studentRepository, GradeCalculator gradingService) {
        this.studentRepository = studentRepository;
        this.gradingService = gradingService;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    public Student getStudentByUsn(String usn) {
        return studentRepository.findByUsn(usn.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with USN: " + usn));
    }

    /** Search box: matches name OR USN. */
    public List<Student> searchStudents(String keyword) {
        if (keyword == null || keyword.isBlank()) return getAllStudents();
        return studentRepository.findByNameContainingIgnoreCaseOrUsnContainingIgnoreCase(keyword, keyword);
    }

    public Student addStudent(StudentRequest request) {
        String usn = request.getUsn().toUpperCase();
        if (studentRepository.existsByUsn(usn)) {
            throw new IllegalArgumentException("A student with USN " + usn + " already exists");
        }
        Student student = new Student(request.getName(), request.getEmail(), usn,
                request.getDepartment(), request.getSemester(), request.getPhone());
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, StudentRequest request) {
        Student student = getStudentById(id);
        String usn = request.getUsn().toUpperCase();
        if (!usn.equals(student.getUsn()) && studentRepository.existsByUsn(usn)) {
            throw new IllegalArgumentException("A student with USN " + usn + " already exists");
        }
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setUsn(usn);
        student.setDepartment(request.getDepartment());
        student.setSemester(request.getSemester());
        student.setPhone(request.getPhone());
        return studentRepository.save(student);
    }

    /** Marks Entry form: saves the 5 subjects; total/%/grade are derived. */
    public Student enterMarks(Long id, MarksRequest request) {
        Student student = getStudentById(id);
        student.setJavaMarks(request.getJavaMarks());
        student.setDataStructuresMarks(request.getDataStructuresMarks());
        student.setMathematicsMarks(request.getMathematicsMarks());
        student.setDigitalElectronicsMarks(request.getDigitalElectronicsMarks());
        student.setComputerNetworksMarks(request.getComputerNetworksMarks());
        return studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        Student student = getStudentById(id); // throws 404 if it does not exist
        studentRepository.delete(student);
    }

    /** Dashboard numbers: total, average %, pass %, passed, failed. */
    public StatsResponse getStats() {
        List<Student> all = studentRepository.findAll();
        long passed = 0, failed = 0, pending = 0;
        double pctSum = 0.0;
        for (Student s : all) {
            if (!s.hasMarksEntered()) { pending++; continue; }
            pctSum += s.calculatePercentage();
            if (gradingService.isPassed(s)) passed++; else failed++;
        }
        long withMarks = passed + failed;
        double avg = withMarks == 0 ? 0.0 : pctSum / withMarks;
        double passPct = withMarks == 0 ? 0.0 : (passed * 100.0) / withMarks;
        return new StatsResponse(all.size(), withMarks, passed, failed, pending, avg, passPct);
    }

    /** Exposed for the marksheet API: grade & result status of one student. */
    public String getGrade(Student student) { return gradingService.calculateGrade(student.calculatePercentage()); }
    public String getStatus(Student student) { return gradingService.getResultStatus(student); }
}
