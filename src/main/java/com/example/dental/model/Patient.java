package com.example.dental.model;
import java.time.LocalDate; import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "patients") @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Patient {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
@Column(name = "full_name", nullable = false, length = 200) private String fullName;
@Column(name = "birth_date") private LocalDate birthDate;
@Column(length = 30) private String phone;
@Column(length = 100) private String email;
}