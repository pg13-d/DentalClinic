package com.example.dental.model;
import java.io.Serializable; import java.util.Objects; import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AppointmentServiceItemId implements Serializable {
private Long appointment; private Long service;
@Override public boolean equals(Object o) { return (o instanceof AppointmentServiceItemId x) && Objects.equals(appointment, x.appointment) && Objects.equals(service, x.service); }
@Override public int hashCode() { return Objects.hash(appointment, service); }
}