package com.example.dental.model;
import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "users") @Getter @Setter @NoArgsConstructor
public class User {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
@Column(unique = true, nullable = false, length = 80) private String username;
@Column(name = "password_hash", nullable = false) private String passwordHash;
@Column(name = "full_name", length = 200) private String fullName;
@ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "role_id") private Role role;
@ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "doctor_id") private Doctor doctor;
@Column(name = "is_admin") private boolean admin;
}