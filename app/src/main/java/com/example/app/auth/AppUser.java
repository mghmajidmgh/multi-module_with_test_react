package com.example.app.auth;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
public class AppUser {
    @Id
    @GeneratedValue
    private Long id;

    private String username;
    private String password; // store encoded

    public AppUser(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public AppUser() {

    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
}
