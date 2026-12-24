package com.example.dental.model;
import java.math.BigDecimal; import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "materials") @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Material {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
@Column(nullable = false, length = 200) private String name;
@Column(nullable = false, length = 20) private String unit;
@Column(nullable = false, precision = 10, scale = 2) private BigDecimal price;
}