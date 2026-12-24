package com.example.dental.service;
import java.util.List; import org.springframework.stereotype.Service;
import com.example.dental.model.Patient; import com.example.dental.repo.*;
@Service
public class PatientService {
private final PatientRepo repo; private final AppointmentRepo appt; private final AuditService audit;
public PatientService(PatientRepo r, AppointmentRepo a, AuditService au) { this.repo = r; this.appt = a; this.audit = au; }
public List list(String q) { return (q != null && !q.isBlank()) ? repo.findByFullNameContainingIgnoreCaseOrPhoneContainingIgnoreCaseOrEmailContainingIgnoreCase(q, q, q) : repo.findAllByOrderByFullNameAsc(); }
public Patient get(Long id) { return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Пациент не найден")); }
public Patient create(Patient p) { p = repo.save(p); audit.log("patient_create", p); return p; }
public Patient update(Long id, Patient data) {
Patient p = get(id); p.setFullName(data.getFullName()); p.setBirthDate(data.getBirthDate()); p.setPhone(data.getPhone()); p.setEmail(data.getEmail());
p = repo.save(p); audit.log("patient_update", p); return p;
}
public void delete(Long id) {
Patient p = get(id);
if (!appt.findByPatientIdOrderByVisitDateDesc(id).isEmpty()) throw new IllegalArgumentException("Нельзя удалить пациента: есть приёмы");
audit.log("patient_delete", p); repo.delete(p);
}
}