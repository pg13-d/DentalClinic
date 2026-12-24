package com.example.dental.repo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.dental.model.Material;
public interface MaterialRepo extends JpaRepository<Material, Long> { List findByNameContainingIgnoreCase(String q); List findAllByOrderByNameAsc(); }