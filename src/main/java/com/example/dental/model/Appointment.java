package com.example.dental.model;
import java.time.LocalDateTime; import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "appointments") @Getter @Setter @NoArgsConstructor
public class Appointment {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
@ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "patient_id") private Patient patient;
@ManyToOne(fetch = FetchType.EAGER, optional = false) @JoinColumn(name = "doctor_id") private Doctor doctor;
@Column(name = "visit_date", nullable = false) private LocalDateTime visitDate;
@Column(columnDefinition = "TEXT") private String complaints;
@Column(columnDefinition = "TEXT") private String diagnosis;
@Column(columnDefinition = "TEXT") private String treatment;
@Column(length = 30) private String status = "planned";
public Appointment(Long id, Patient p, Doctor d, LocalDateTime vd, String c, String diag, String tr) {
this.id = id; this.patient = p; this.doctor = d; this.visitDate = vd;
this.complaints = c; this.diagnosis = diag; this.treatment = tr; this.status = "planned";
}
}