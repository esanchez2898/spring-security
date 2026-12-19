package com.spring_security.demo;

import jakarta.persistence.*;

@Entity
@Table(name = "app_users")
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    // BCrypt hash is 60 chars; 100 leaves room for the {bcrypt} prefix later
    @Column(nullable = false, length = 100)
    private String password;

    protected AppUser() {} // required by JPA

    public AppUser(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
}