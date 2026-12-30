package com.college.marks.model;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;

/**
 * ABSTRACTION + INHERITANCE (OOP)
 * -------------------------------
 * Person is an abstract base class. It defines the common state (name, email)
 * and the common contract (getRole, validate) that every person type in the
 * system must fulfil, without specifying HOW.
 *
 * @MappedSuperclass tells JPA: "do not create a table for Person;
 * copy these columns into the tables of its subclasses (Student, User)."
 */
@MappedSuperclass
public abstract class Person {

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 120)
    private String email;

    protected Person() { } // required by JPA / subclasses

    protected Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    /** Abstract method - every subclass MUST implement it (forms of polymorphism). */
    public abstract String getRole();

    /** Common validation rule shared by all subclasses. */
    public boolean validate() {
        return name != null && name.trim().length() >= 3;
    }

    // --- Encapsulation: private fields, accessed only through getters/setters ---
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
