package com.college.marks.service;

import com.college.marks.model.Student;

/**
 * ABSTRACTION (interface)
 * -----------------------
 * Defines WHAT the grading rules are, without saying HOW.
 * The controller/service code depends on this interface, so the grading
 * implementation can be changed (e.g. university rule) without touching
 * any other class. This is runtime POLYMORPHISM in Java.
 */
public interface GradeCalculator {

    /** Grade from percentage: 90+ A+, 80+ A, 70+ B, 60+ C, 50+ D, else Fail. */
    String calculateGrade(double percentage);

    /** Pass = every subject >= 35 AND overall percentage >= 50. */
    boolean isPassed(Student student);

    /** Human-readable result: "Pass", "Fail" or "Not Entered". */
    String getResultStatus(Student student);
}
