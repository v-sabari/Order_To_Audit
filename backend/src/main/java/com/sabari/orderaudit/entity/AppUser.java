package com.sabari.orderaudit.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "app_user")
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String passwordHash;
    private String fullName;
    private String role;
    private boolean active = true;
    private LocalDateTime createdAt = LocalDateTime.now();

    protected AppUser(){

    }

    public AppUser(String username,String passwordHash, String fullName, String role) {
        this.username = username;
        this.passwordHash=passwordHash;
        this.fullName=fullName;
        this.role=role;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getFullName() {
        return fullName;
    }

    public String getRole() {
        return role;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }








}
