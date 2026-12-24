package com.example.dental.model;
import java.math.BigDecimal; import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "appointment_materials") @IdClass(AppointmentMaterialId.class) @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AppointmentMaterial {
@Id @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "appointment_id") private Appointment appointment;
@Id @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "material_id") private Material material;
@Column(nullable = false, precision = 10, scale = 2) private BigDecimal quantity;
}