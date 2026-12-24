package com.example.dental.web;
import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes; import com.example.dental.service.UserService;
@Controller
public class AuthController {
private final UserService userService;
public AuthController(UserService u) { this.userService = u; }
@GetMapping("/login") public String login() { return "login"; }
@GetMapping("/register") public String regForm() { return "register"; }
@PostMapping("/register")
public String register(@RequestParam String username, @RequestParam String fullName, @RequestParam String password, RedirectAttributes ra, Model m) {
try { userService.register(username, fullName, password); ra.addFlashAttribute("msg", "Регистрация успешна"); return "redirect:/login"; }
catch (Exception e) { m.addAttribute("error", e.getMessage()); return "register"; }
}
}