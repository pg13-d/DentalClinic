package com.example.dental.model;
import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "supplier_materials") @IdClass(SupplierMaterialId.class) @Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class SupplierMaterial {
@Id @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "supplier_id") private Supplier supplier;
@Id @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "material_id") private Material material;
}