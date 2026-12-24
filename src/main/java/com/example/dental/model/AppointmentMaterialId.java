package com.example.dental.model;
import java.io.Serializable; import java.util.Objects; import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AppointmentMaterialId implements Serializable {
private Long appointment; private Long material;
@Override public boolean equals(Object o) { return (o instanceof AppointmentMaterialId x) && Objects.equals(appointment, x.appointment) && Objects.equals(material, x.material); }
@Override public int hashCode() { return Objects.hash(appointment, material); }
}