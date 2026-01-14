package com.pm.login_register.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user_profiles")
public class UserProfile {

    @Id
    private Long userId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    private String image;
    private String fullname;
    private String email;

    public UserProfile(User user, String image, String fullname, String email) {
        this.user = user;
        this.image = image;
        this.fullname = fullname;
        this.email = email;
    }

    public UserProfile() {
    }

    public UserProfile(Long id, String fullname, String image, String email) {
        this.userId = id;
        this.image = image;
        this.fullname = fullname;
        this.email = email;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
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

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
