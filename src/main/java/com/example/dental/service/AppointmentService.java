package com.example.dental.service;
import java.math.BigDecimal; import java.time.*; import java.util.List; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import com.example.dental.model.*; import com.example.dental.repo.*;
@Service
public class AppointmentService {
private static final LocalTime OPEN = LocalTime.of(8, 0);
private static final LocalTime CLOSE = LocalTime.of(20, 0);
private final AppointmentRepo repo; private final AppointmentMaterialRepo amRepo; private final AppointmentServiceItemRepo asRepo;
private final PatientRepo patientRepo; private final DoctorRepo doctorRepo; private final MaterialRepo materialRepo; private final ServiceItemRepo serviceRepo; private final AuditService audit;
public AppointmentService(AppointmentRepo r, AppointmentMaterialRepo am, AppointmentServiceItemRepo as, PatientRepo p, DoctorRepo d, MaterialRepo m, ServiceItemRepo s, AuditService au) {
this.repo = r; this.amRepo = am; this.asRepo = as; this.patientRepo = p; this.doctorRepo = d; this.materialRepo = m; this.serviceRepo = s; this.audit = au;
}
public List list(String q) { return repo.findAllByOrderByVisitDateDesc(); }
public Appointment get(Long id) { return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Приём не найден")); }
@Transactional
public Appointment create(Long pid, Long did, LocalDateTime vd, String c, String diag, String tr, List<Long> mIds, List<Long> sIds) {
validateTime(vd);
Appointment a = repo.save(new Appointment(null, patientRepo.findById(pid).orElseThrow(), doctorRepo.findById(did).orElseThrow(), vd, c, diag, tr));
saveMaterials(a, mIds); saveServices(a, sIds); audit.log("appointment_create", a); return a;
}
@Transactional
public Appointment update(Long id, Long pid, Long did, LocalDateTime vd, String c, String diag, String tr, List<Long> mIds, List<Long> sIds) {
validateTime(vd);
Appointment a = get(id); a.setPatient(patientRepo.findById(pid).orElseThrow()); a.setDoctor(doctorRepo.findById(did).orElseThrow());
a.setVisitDate(vd); a.setComplaints(c); a.setDiagnosis(diag); a.setTreatment(tr); a = repo.save(a);
amRepo.deleteByAppointmentId(id); asRepo.deleteByAppointmentId(id); saveMaterials(a, mIds); saveServices(a, sIds);
audit.log("appointment_update", a); return a;
}
@Transactional
public void delete(Long id) {
Appointment a = get(id); amRepo.deleteByAppointmentId(id); asRepo.deleteByAppointmentId(id); audit.log("appointment_delete", a); repo.delete(a);
}
public List<AppointmentMaterial> materialsOf(Long id) { return amRepo.findByAppointmentId(id); }
public List<AppointmentServiceItem> servicesOf(Long id) { return asRepo.findByAppointmentId(id); }
private void validateTime(LocalDateTime dt) {
if (dt == null || dt.toLocalTime().isBefore(OPEN) || dt.toLocalTime().isAfter(CLOSE))
throw new IllegalArgumentException("Запись возможна только с 8:00 до 20:00");
}
private void saveMaterials(Appointment a, List<Long> ids) { if (ids != null) ids.forEach(id -> materialRepo.findById(id).ifPresent(m -> amRepo.save(new AppointmentMaterial(a, m, BigDecimal.ONE)))); }
private void saveServices(Appointment a, List<Long> ids) { if (ids != null) ids.forEach(id -> serviceRepo.findById(id).ifPresent(s -> asRepo.save(new AppointmentServiceItem(a, s, 1)))); }
}