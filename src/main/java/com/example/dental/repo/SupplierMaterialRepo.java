package com.example.dental.repo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.dental.model.*;
public interface SupplierMaterialRepo extends JpaRepository<SupplierMaterial, SupplierMaterialId> { List findBySupplierId(Long id); List findByMaterialId(Long id); }