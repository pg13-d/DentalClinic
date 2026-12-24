package com.example.dental.repo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.dental.model.Doctor;
public interface DoctorRepo extends JpaRepository<Doctor, Long> { List findByFullNameContainingIgnoreCaseOrSpecializationContainingIgnoreCase(String n, String s); List findAllByOrderByFullNameAsc(); }