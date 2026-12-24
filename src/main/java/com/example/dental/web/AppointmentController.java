package com.example.dental.web;
import java.time.LocalDateTime; import java.util.List;
import org.springframework.format.annotation.DateTimeFormat; import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller; import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes; import com.example.dental.model.Appointment; import com.example.dental.service.*;
@Controller @RequestMapping("/appointments")
public class AppointmentController {
private final AppointmentService service; private final PatientService ps; private final DoctorService ds; private final ServiceItemService sv; private final MaterialService ms;
public AppointmentController(AppointmentService s, PatientService p, DoctorService d, ServiceItemService sv, MaterialService m) { this.service = s; this.ps = p; this.ds = d; this.sv = sv; this.ms = m; }
@GetMapping public String list(@RequestParam(required = false) String q, Model m) { m.addAttribute("items", service.list(q)); return "appointments/list"; }
@GetMapping("/new") public String createForm(Model m) { fill(m, new Appointment(), List.of(), List.of()); return "appointments/form"; }
@PostMapping
public String create(@RequestParam Long patientId, @RequestParam Long doctorId, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime visitDate,
@RequestParam(required = false) String complaints, @RequestParam(required = false) String diagnosis, @RequestParam(required = false) String treatment,
@RequestParam(required = false) List<Long> materialIds, @RequestParam(required = false) List<Long> serviceIds, RedirectAttributes ra) {
try { service.create(patientId, doctorId, visitDate, complaints, diagnosis, treatment, materialIds, serviceIds); ra.addFlashAttribute("msg", "Запись создана"); return "redirect:/appointments"; }
catch (Exception e) { ra.addFlashAttribute("error", e.getMessage()); return "redirect:/appointments/new"; }
}
@PreAuthorize("hasAnyRole('ADMIN','MANAGER')") @GetMapping("/{id}/edit")
public String editForm(@PathVariable Long id, Model m) {
Appointment a = service.get(id);
fill(m, a, service.servicesOf(id).stream().map(x -> x.getService().getId()).toList(), service.materialsOf(id).stream().map(x -> x.getMaterial().getId()).toList());
return "appointments/form";
}
@PreAuthorize("hasAnyRole('ADMIN','MANAGER')") @PostMapping("/{id}")
public String update(@PathVariable Long id, @RequestParam Long patientId, @RequestParam Long doctorId, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime visitDate,
@RequestParam(required = false) String complaints, @RequestParam(required = false) String diagnosis, @RequestParam(required = false) String treatment,
@RequestParam(required = false) List<Long> materialIds, @RequestParam(required = false) List<Long> serviceIds, RedirectAttributes ra) {
try { service.update(id, patientId, doctorId, visitDate, complaints, diagnosis, treatment, materialIds, serviceIds); ra.addFlashAttribute("msg", "Обновлено"); return "redirect:/appointments"; }
catch (Exception e) { ra.addFlashAttribute("error", e.getMessage()); return "redirect:/appointments/" + id + "/edit"; }
}
@PreAuthorize("hasRole('ADMIN')") @PostMapping("/{id}/delete")
public String delete(@PathVariable Long id, RedirectAttributes ra) { service.delete(id); ra.addFlashAttribute("msg", "Удалено"); return "redirect:/appointments"; }
private void fill(Model m, Appointment item, List sIds, List mIds) {
m.addAttribute("item", item); m.addAttribute("patients", ps.list(null)); m.addAttribute("doctors", ds.list(null));
m.addAttribute("services", sv.list(null, "name")); m.addAttribute("materials", ms.list(null)); m.addAttribute("selServices", sIds); m.addAttribute("selMaterials", mIds);
}
}