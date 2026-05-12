package com.pfe.startup.dto;
public class LoginRequest {
    private String email, password;
    public String getEmail()    { return email; }
    public String getPassword() { return password; }
    public void setEmail(String v)    { email=v; }
    public void setPassword(String v) { password=v; }
}