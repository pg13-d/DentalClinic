package com.example.dental.config;
import java.security.Principal;
import org.springframework.web.bind.annotation.*;
import com.example.dental.model.User;
import com.example.dental.repo.UserRepo;
@ControllerAdvice
public class GlobalModelAdvice {
private final UserRepo userRepo;
public GlobalModelAdvice(UserRepo u) { this.userRepo = u; }
@ModelAttribute("currentUser")
public User currentUser(Principal p) { return p == null ? null : userRepo.findByUsername(p.getName()).orElse(null); }
}