package com.example.dental.web;
import org.springframework.security.access.prepost.PreAuthorize; import org.springframework.stereotype.Controller; import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping; import com.example.dental.repo.AuditLogRepo;
@Controller @PreAuthorize("hasRole('ADMIN')")
public class AuditController {
private final AuditLogRepo repo;
public AuditController(AuditLogRepo r) { this.repo = r; }
@GetMapping("/audit") public String list(Model m) { m.addAttribute("items", repo.findTop200ByOrderByCreatedAtDesc()); return "audit/list"; }
}