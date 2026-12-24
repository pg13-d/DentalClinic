package com.example.dental.model;
import java.io.Serializable; import java.util.Objects; import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class SupplierMaterialId implements Serializable {
private Long supplier; private Long material;
@Override public boolean equals(Object o) { return (o instanceof SupplierMaterialId x) && Objects.equals(supplier, x.supplier) && Objects.equals(material, x.material); }
@Override public int hashCode() { return Objects.hash(supplier, material); }
}