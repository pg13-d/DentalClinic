package com.example.dental.repo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.dental.model.Patient;
public interface PatientRepo extends JpaRepository<Patient, Long> { List findByFullNameContainingIgnoreCaseOrPhoneContainingIgnoreCaseOrEmailContainingIgnoreCase(String f, String p, String e); List findAllByOrderByFullNameAsc(); }