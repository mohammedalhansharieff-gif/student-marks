package com.college.marks.dto;

/** Response sent after a successful admin login. */
public class AuthResponse {
    private String token;
    private String username;
    private String role;
    private String message;

    public AuthResponse(String token, String username, String role, String message) {
        this.token = token; this.username = username; this.role = role; this.message = message;
    }
    public String getToken() { return token; }
    public String getUsername() { return username; }
    public String getRole() { return role; }
    public String getMessage() { return message; }
}
