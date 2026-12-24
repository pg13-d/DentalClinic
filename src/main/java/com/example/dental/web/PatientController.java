package com.example.dental.web;
import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.stereotype.Controller; import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.dental.model.Patient; import com.example.dental.service.PatientService;
@Controller @RequestMapping("/patients")
public class PatientController {
private final PatientService service;
public PatientController(PatientService s) { this.service = s; }
@GetMapping public String list(@RequestParam(required = false) String q, Model m) { m.addAttribute("items", service.list(q)); m.addAttribute("q", q == null ? "" : q); return "patients/list"; }
@PreAuthorize("hasAnyRole('ADMIN','MANAGER')") @GetMapping("/new") public String createForm(Model m) { m.addAttribute("item", new Patient()); return "patients/form"; }
@PreAuthorize("hasAnyRole('ADMIN','MANAGER')") @PostMapping public String create(@ModelAttribute Patient item, RedirectAttributes ra) { service.create(item); ra.addFlashAttribute("msg", "Пациент добавлен"); return "redirect:/patients"; }
@PreAuthorize("hasAnyRole('ADMIN','MANAGER')") @GetMapping("/{id}/edit") public String editForm(@PathVariable Long id, Model m) { m.addAttribute("item", service.get(id)); return "patients/form"; }
@PreAuthorize("hasAnyRole('ADMIN','MANAGER')") @PostMapping("/{id}") public String update(@PathVariable Long id, @ModelAttribute Patient item, RedirectAttributes ra) { service.update(id, item); ra.addFlashAttribute("msg", "Обновлено"); return "redirect:/patients"; }
@PreAuthorize("hasRole('ADMIN')") @PostMapping("/{id}/delete") public String delete(@PathVariable Long id, RedirectAttributes ra) {
try { service.delete(id); ra.addFlashAttribute("msg", "Удалено"); } catch (Exception e) { ra.addFlashAttribute("error", e.getMessage()); } return "redirect:/patients";
}
}