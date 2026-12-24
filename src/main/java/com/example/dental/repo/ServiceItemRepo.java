package com.example.dental.repo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.dental.model.ServiceItem;
public interface ServiceItemRepo extends JpaRepository<ServiceItem, Long> { List findByNameContainingIgnoreCase(String q); List findAllByOrderByNameAsc(); }