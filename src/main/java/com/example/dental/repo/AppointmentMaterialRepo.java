package com.example.dental.repo;
import java.util.List;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import com.example.dental.model.*;
public interface AppointmentMaterialRepo extends JpaRepository<AppointmentMaterial, AppointmentMaterialId> { List<AppointmentMaterial> findByAppointmentId(Long id); List findByMaterialId(Long id); @Modifying @Query("delete from AppointmentMaterial x where x.appointment.id = :id") int deleteByAppointmentId(@Param("id") Long id); }