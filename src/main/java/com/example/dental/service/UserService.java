package com.example.dental.service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.dental.model.User; import com.example.dental.repo.*;
@Service
public class UserService {
private final UserRepo userRepo; private final RoleRepo roleRepo; private final PasswordEncoder enc; private final AuditService audit;
public UserService(UserRepo u, RoleRepo r, PasswordEncoder e, AuditService a) { this.userRepo = u; this.roleRepo = r; this.enc = e; this.audit = a; }
public User register(String username, String fullName, String password) {
if (userRepo.findByUsername(username).isPresent()) throw new IllegalArgumentException("Логин занят");
User u = new User(); u.setUsername(username.trim()); u.setFullName(fullName);
u.setPasswordHash(enc.encode(password)); u.setRole(roleRepo.findByName("user").orElse(null));
u = userRepo.save(u); audit.log("register", u); return u;
}
}