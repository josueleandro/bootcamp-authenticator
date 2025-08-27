package com.authservice.authservice.infrastructure.adapter.out.persistence.r2dbc;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;
import java.util.Set;

@Table("users")
public class UserEntity {
    @Id public String id;
    public String firstName;
    public String lastName;
    public String email;
    public String passwordHash;
    public Double baseSalary;
    //public Set<String> roles;
    public Instant createdAt;
}
