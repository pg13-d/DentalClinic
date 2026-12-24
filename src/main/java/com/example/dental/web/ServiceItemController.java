package com.example.dental.web;
import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.stereotype.Controller; import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.dental.model.ServiceItem; import com.example.dental.service.ServiceItemService;
@Controller @RequestMapping("/services")
public class ServiceItemController {
private final ServiceItemService service;
public ServiceItemController(ServiceItemService s) { this.service = s; }
@GetMapping public String list(@RequestParam(required = false) String q, @RequestParam(required = false, defaultValue = "name") String sort, Model m) {
m.addAttribute("items", service.list(q, sort)); m.addAttribute("q", q == null ? "" : q); m.addAttribute("sort", sort); return "services/list";
}
@PreAuthorize("hasAnyRole('ADMIN','MANAGER')") @GetMapping("/new") public String createForm(Model m) { m.addAttribute("item", new ServiceItem()); return "services/form"; }
@PreAuthorize("hasAnyRole('ADMIN','MANAGER')") @PostMapping public String create(@ModelAttribute ServiceItem item, RedirectAttributes ra) { service.create(item); ra.addFlashAttribute("msg", "Услуга добавлена"); return "redirect:/services"; }
@PreAuthorize("hasAnyRole('ADMIN','MANAGER')") @GetMapping("/{id}/edit") public String editForm(@PathVariable Long id, Model m) { m.addAttribute("item", service.get(id)); return "services/form"; }
@PreAuthorize("hasAnyRole('ADMIN','MANAGER')") @PostMapping("/{id}") public String update(@PathVariable Long id, @ModelAttribute ServiceItem item, RedirectAttributes ra) { service.update(id, item); ra.addFlashAttribute("msg", "Обновлено"); return "redirect:/services"; }
@PreAuthorize("hasRole('ADMIN')") @PostMapping("/{id}/delete") public String delete(@PathVariable Long id, RedirectAttributes ra) {
try { service.delete(id); ra.addFlashAttribute("msg", "Удалено"); } catch (Exception e) { ra.addFlashAttribute("error", e.getMessage()); } return "redirect:/services";
}
}