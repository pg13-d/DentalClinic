package com.example.dental.repo;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.dental.model.Role;
public interface RoleRepo extends JpaRepository<Role, Long> { Optional<Role> findByName(String name); }