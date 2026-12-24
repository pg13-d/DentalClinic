package com.example.dental.repo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.dental.model.Appointment;
public interface AppointmentRepo extends JpaRepository<Appointment, Long> { List findAllByOrderByVisitDateDesc(); List findByPatientIdOrderByVisitDateDesc(Long id); List findByDoctorIdOrderByVisitDateDesc(Long id); }