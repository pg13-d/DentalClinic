package com.example.dental.service;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.example.dental.model.*; import com.example.dental.repo.*;
@Service
public class AuditService {
private final AuditLogRepo repo; private final UserRepo userRepo;
public AuditService(AuditLogRepo r, UserRepo u) { this.repo = r; this.userRepo = u; }
public void log(String action, Object obj) {
var auth = SecurityContextHolder.getContext().getAuthentication();
User user = (auth != null && auth.getName() != null) ? userRepo.findByUsername(auth.getName()).orElse(null) : null;
AuditLog l = new AuditLog(); l.setUser(user); l.setAction(action); l.setObjectRepr(obj == null ? "" : obj.toString());
repo.save(l);
}
}