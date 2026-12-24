package com.example.dental.model;
import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "suppliers") @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Supplier {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
@Column(nullable = false, length = 200) private String name;
@Column(length = 12) private String inn;
@Column(name = "contact_person", length = 200) private String contactPerson;
}