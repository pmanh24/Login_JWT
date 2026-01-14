package com.pm.login_register.dto;

public class RegisterRequest {
    private String username;
    private String password;
    private String role;

    private String image;
    private String fullname;
    private String email;

    public RegisterRequest(String password, String username, String role, String image, String fullname, String email) {
        this.password = password;
        this.username = username;
        this.role = role;
        this.image = image;
        this.fullname = fullname;
        this.email = email;
    }

    public RegisterRequest() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
