package com.college.marks.model;

import jakarta.persistence.*;

/**
 * STUDENT ENTITY  (Inheritance: Student extends Person)
 * ------------------------------------------------------
 * One row in the MySQL table "students".
 * Marks fields are nullable: a newly admitted student has no marks yet.
 * Total / percentage / grade are DERIVED values, computed by methods
 * (encapsulation) instead of being stored - they can never go out of sync
 * with the subject marks.
 */
@Entity
@Table(name = "students")
public class Student extends Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** University Seat Number, e.g. 1MS22CS001 - unique for every student. */
    @Column(nullable = false, unique = true, length = 15)
    private String usn;

    @Column(nullable = false, length = 80)
    private String department;

    @Column(nullable = false)
    private int semester;

    @Column(length = 15)
    private String phone;

    // ----- Five subjects, each out of 100 (null = marks not entered yet) -----
    private Integer javaMarks;
    private Integer dataStructuresMarks;
    private Integer mathematicsMarks;
    private Integer digitalElectronicsMarks;
    private Integer computerNetworksMarks;

    // ----- Constructors -----
    public Student() { super(); }

    public Student(String name, String email, String usn, String department, int semester, String phone) {
        super(name, email);
        this.usn = usn;
        this.department = department;
        this.semester = semester;
        this.phone = phone;
    }

    /** Polymorphism: Student-specific implementation of the abstract method. */
    @Override
    public String getRole() {
        return "STUDENT";
    }

    @Override
    public boolean validate() {
        return super.validate() && usn != null && usn.trim().length() == 10
               && semester >= 1 && semester <= 8;
    }

    /** True only when marks exist for ALL five subjects. */
    public boolean hasMarksEntered() {
        return javaMarks != null && dataStructuresMarks != null && mathematicsMarks != null
            && digitalElectronicsMarks != null && computerNetworksMarks != null;
    }

    /** Total out of 500 (returns 0 when marks are not entered yet). */
    public int calculateTotal() {
        if (!hasMarksEntered()) return 0;
        return javaMarks + dataStructuresMarks + mathematicsMarks
             + digitalElectronicsMarks + computerNetworksMarks;
    }

    /** Percentage = total / 500 * 100  (== simple average of the 5 subjects). */
    public double calculatePercentage() {
        if (!hasMarksEntered()) return 0.0;
        return calculateTotal() / 5.0;
    }

    // ----- Getters & Setters (Encapsulation) -----
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsn() { return usn; }
    public void setUsn(String usn) { this.usn = usn; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Integer getJavaMarks() { return javaMarks; }
    public void setJavaMarks(Integer javaMarks) { this.javaMarks = javaMarks; }
    public Integer getDataStructuresMarks() { return dataStructuresMarks; }
    public void setDataStructuresMarks(Integer v) { this.dataStructuresMarks = v; }
    public Integer getMathematicsMarks() { return mathematicsMarks; }
    public void setMathematicsMarks(Integer v) { this.mathematicsMarks = v; }
    public Integer getDigitalElectronicsMarks() { return digitalElectronicsMarks; }
    public void setDigitalElectronicsMarks(Integer v) { this.digitalElectronicsMarks = v; }
    public Integer getComputerNetworksMarks() { return computerNetworksMarks; }
    public void setComputerNetworksMarks(Integer v) { this.computerNetworksMarks = v; }
}
