package com.authservice.authservice.domain.model;

import java.time.Instant;
import java.util.Set;

public class User {
    private final String id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String passwordHash;
    private final Double baseSalary;
    //private final Set<Role> roles;
    private final Instant createdAt;

    /*public User(String id, String firstName, String lastName, String email,
                String passwordHash, Double baseSalary, Set<Role> roles, Instant createdAt) {*/
    public User(String id, String firstName, String lastName, String email,
                String passwordHash, Double baseSalary, Instant createdAt) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.passwordHash = passwordHash;
        this.baseSalary = baseSalary;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public Double getBaseSalary() { return baseSalary; }
    public Instant getCreatedAt() { return createdAt; }
}
