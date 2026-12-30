package com.college.marks.dto;

/**
 * Dashboard summary numbers, computed by StudentService:
 * total students, average %, pass %, passed, failed.
 */
public class StatsResponse {
    private long totalStudents;
    private long studentsWithMarks;
    private long passed;
    private long failed;
    private long pending;
    private double averagePercentage;
    private double passPercentage;

    public StatsResponse(long totalStudents, long studentsWithMarks, long passed, long failed,
                         long pending, double averagePercentage, double passPercentage) {
        this.totalStudents = totalStudents;
        this.studentsWithMarks = studentsWithMarks;
        this.passed = passed;
        this.failed = failed;
        this.pending = pending;
        this.averagePercentage = averagePercentage;
        this.passPercentage = passPercentage;
    }
    public long getTotalStudents() { return totalStudents; }
    public long getStudentsWithMarks() { return studentsWithMarks; }
    public long getPassed() { return passed; }
    public long getFailed() { return failed; }
    public long getPending() { return pending; }
    public double getAveragePercentage() { return averagePercentage; }
    public double getPassPercentage() { return passPercentage; }
}
