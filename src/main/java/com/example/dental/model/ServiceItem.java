package com.example.dental.model;
import java.math.BigDecimal; import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "services") @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ServiceItem {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
@Column(nullable = false, length = 200) private String name;
@Column(length = 50) private String category;
@Column(nullable = false, precision = 10, scale = 2) private BigDecimal price;
@Column(name = "duration_min") private Integer durationMin = 30;
@Column(columnDefinition = "TEXT") private String description;
}