package com.example.dental.model;
import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "roles") @Getter @Setter @NoArgsConstructor
public class Role {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
@Column(unique = true, nullable = false, length = 30) private String name;
@Column(length = 200) private String description;
public Role(String name, String description) { this.name = name; this.description = description; }
}