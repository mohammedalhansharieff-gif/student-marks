package com.college.marks.model;

import jakarta.persistence.*;

/**
 * Admin user account for the login page.
 * Another subclass of Person - proves Inheritance is reused, not duplicated.
 */
@Entity
@Table(name = "users")
public class User extends Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    /** NOTE for viva: passwords must be BCrypt-hashed in production.
        Plain text is used here only to keep the college demo simple. */
    @Column(nullable = false)
    private String password;

    @Column(length = 30)
    private String role = "ADMIN";

    public User() { super(); }

    public User(String name, String email, String username, String password) {
        super(name, email);
        this.username = username;
        this.password = password;
    }

    @Override
    public String getRole() {
        return role == null ? "USER" : role;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(String role) { this.role = role; }
}
