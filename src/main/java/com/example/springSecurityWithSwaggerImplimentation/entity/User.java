package com.example.springSecurityWithSwaggerImplimentation.entity;

import com.example.springSecurityWithSwaggerImplimentation.Enums.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)   // Store enum as string (USER / ADMIN)
    @Column(nullable = false)
    private Role role;
}
