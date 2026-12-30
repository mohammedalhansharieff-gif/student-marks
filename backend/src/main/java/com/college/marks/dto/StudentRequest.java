package com.college.marks.dto;

import jakarta.validation.constraints.*;

/**
 * DTO (Data Transfer Object) for the Add/Edit Student forms.
 * Validation annotations run automatically when the controller uses @Valid.
 * Marks fields use @Min(0) / @Max(100) - this is the server-side guarantee
 * that marks above 100 or below 0 can never be saved.
 */
public class StudentRequest {

    @NotBlank(message = "Student name is required")
    @Size(min = 3, max = 100, message = "Name must be at least 3 characters")
    private String name;

    @NotBlank(message = "USN is required")
    @Pattern(regexp = "^[0-9A-Za-z]{10}$", message = "USN must be 10 characters, e.g. 1MS22CS001")
    private String usn;

    @NotBlank(message = "Department is required")
    private String department;

    @Min(value = 1, message = "Semester must be between 1 and 8")
    @Max(value = 8, message = "Semester must be between 1 and 8")
    private int semester;

    @Email(message = "Invalid email address")
    private String email;

    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Enter a valid 10-digit mobile number")
    private String phone;

    // Getters & setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getUsn() { return usn; }
    public void setUsn(String usn) { this.usn = usn; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
