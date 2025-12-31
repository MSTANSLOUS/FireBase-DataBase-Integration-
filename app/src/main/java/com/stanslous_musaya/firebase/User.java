package com.stanslous_musaya.firebase;

public class User {
    private String email;
    private long timestamp;

    // Empty constructor REQUIRED for Firebase
    public User() {
    }

    // Constructor with parameters
    public User(String email, long timestamp) {
        this.email = email;
        this.timestamp = timestamp;
    }

    // Getters and setters REQUIRED for Firebase
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}