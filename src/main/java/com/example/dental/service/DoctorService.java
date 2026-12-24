package com.example.dental.service;
import java.util.List; import org.springframework.stereotype.Service;
import com.example.dental.model.Doctor; import com.example.dental.repo.*;
@Service
public class DoctorService {
private final DoctorRepo repo; private final AppointmentRepo appt; private final AuditService audit;
public DoctorService(DoctorRepo r, AppointmentRepo a, AuditService au) { this.repo = r; this.appt = a; this.audit = au; }
public List list(String q) { return (q != null && !q.isBlank()) ? repo.findByFullNameContainingIgnoreCaseOrSpecializationContainingIgnoreCase(q, q) : repo.findAllByOrderByFullNameAsc(); }
public Doctor get(Long id) { return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Врач не найден")); }
public Doctor create(Doctor d) { d = repo.save(d); audit.log("doctor_create", d); return d; }
public Doctor update(Long id, Doctor data) {
Doctor d = get(id); d.setFullName(data.getFullName()); d.setSpecialization(data.getSpecialization()); d.setFirstAppointmentDate(data.getFirstAppointmentDate());
d = repo.save(d); audit.log("doctor_update", d); return d;
}
public void delete(Long id) {
Doctor d = get(id);
if (!appt.findByDoctorIdOrderByVisitDateDesc(id).isEmpty()) throw new IllegalArgumentException("Нельзя удалить врача: есть приёмы");
audit.log("doctor_delete", d); repo.delete(d);
}
}