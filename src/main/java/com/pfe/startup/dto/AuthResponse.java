package com.pfe.startup.dto;
public class AuthResponse {
    private String token, role, email;
    private Long userId;
    public AuthResponse() {}
    public AuthResponse(String token, String role, String email, Long userId) {
        this.token=token; this.role=role; this.email=email; this.userId=userId;
    }
    public String getToken()  { return token; }
    public String getRole()   { return role; }
    public String getEmail()  { return email; }
    public Long   getUserId() { return userId; }
}