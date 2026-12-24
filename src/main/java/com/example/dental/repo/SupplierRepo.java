package com.example.dental.repo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.dental.model.Supplier;
public interface SupplierRepo extends JpaRepository<Supplier, Long> { List findByNameContainingIgnoreCaseOrContactPersonContainingIgnoreCase(String n, String c); List findAllByOrderByNameAsc(); }