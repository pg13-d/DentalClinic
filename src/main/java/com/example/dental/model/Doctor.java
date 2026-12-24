package com.example.dental.model;
import java.time.*; import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "doctors") @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Doctor {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
@Column(name = "full_name", nullable = false, length = 200) private String fullName;
@Column(nullable = false, length = 50) private String specialization;
@Column(name = "first_appointment_date") private LocalDate firstAppointmentDate;
@Column(name = "experience_years") private Integer experienceYears;
@PrePersist @PreUpdate void recomputeExperience() {
experienceYears = (firstAppointmentDate == null) ? null : Period.between(firstAppointmentDate, LocalDate.now()).getYears();
}
}