package com.college.marks.service;

import com.college.marks.model.Student;
import org.springframework.stereotype.Service;

/**
 * Implementation of GradeCalculator (Polymorphism):
 * wherever a GradeCalculator is required, this class does the job.
 */
@Service
public class StandardGradingService implements GradeCalculator {

    public static final int PASS_MARK_PER_SUBJECT = 35;
    public static final int TOTAL_MAX_MARKS = 500;

    @Override
    public String calculateGrade(double percentage) {
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        return "Fail";
    }

    @Override
    public boolean isPassed(Student student) {
        if (student == null || !student.hasMarksEntered()) return false;
        boolean allSubjectsPassed =
                student.getJavaMarks() >= PASS_MARK_PER_SUBJECT &&
                student.getDataStructuresMarks() >= PASS_MARK_PER_SUBJECT &&
                student.getMathematicsMarks() >= PASS_MARK_PER_SUBJECT &&
                student.getDigitalElectronicsMarks() >= PASS_MARK_PER_SUBJECT &&
                student.getComputerNetworksMarks() >= PASS_MARK_PER_SUBJECT;
        return allSubjectsPassed && student.calculatePercentage() >= 50;
    }

    @Override
    public String getResultStatus(Student student) {
        if (student == null || !student.hasMarksEntered()) return "Not Entered";
        return isPassed(student) ? "Pass" : "Fail";
    }
}
