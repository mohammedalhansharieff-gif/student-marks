package com.college.marks;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the Java-Based Student Marks Management System.
 * Run this class (or: mvn spring-boot:run) to start the REST backend on port 8080.
 */
@SpringBootApplication
public class StudentMarksApplication {
    public static void main(String[] args) {
        SpringApplication.run(StudentMarksApplication.class, args);
    }
}
