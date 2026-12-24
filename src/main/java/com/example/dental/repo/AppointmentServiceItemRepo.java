package com.example.dental.repo;
import java.util.List;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import com.example.dental.model.*;
public interface AppointmentServiceItemRepo extends JpaRepository<AppointmentServiceItem, AppointmentServiceItemId> { List<AppointmentServiceItem> findByAppointmentId(Long id); List findByServiceId(Long id); @Modifying @Query("delete from AppointmentServiceItem x where x.appointment.id = :id") int deleteByAppointmentId(@Param("id") Long id); }