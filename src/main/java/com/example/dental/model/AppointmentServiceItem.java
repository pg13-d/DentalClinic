package com.example.dental.model;
import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "appointment_services") @IdClass(AppointmentServiceItemId.class) @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AppointmentServiceItem {
@Id @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "appointment_id") private Appointment appointment;
@Id @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "service_id") private ServiceItem service;
private Integer quantity = 1;
}