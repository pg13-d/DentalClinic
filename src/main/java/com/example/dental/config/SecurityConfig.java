package com.example.dental.config;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.example.dental.repo.UserRepo;

@Configuration @EnableWebSecurity @EnableMethodSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(a -> a.requestMatchers("/login", "/register", "/css/**", "/h2-console/**", "/error").permitAll().anyRequest().authenticated())
            .formLogin(f -> f.loginPage("/login").loginProcessingUrl("/login").defaultSuccessUrl("/doctors", true).permitAll())
            .logout(l -> l.logoutUrl("/logout").logoutSuccessUrl("/login"))
            .headers(h -> h.frameOptions(f -> f.sameOrigin()))
            .csrf(c -> c.ignoringRequestMatchers("/h2-console/**"));
        return http.build();
    }
    @Bean public PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }
    @Bean
    public UserDetailsService userDetailsService(UserRepo userRepo) {
        return username -> {
            var u = userRepo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
            String role = (u.getRole() != null ? u.getRole().getName() : "guest").toUpperCase();
            return User.withUsername(u.getUsername()).password(u.getPasswordHash()).roles(role).build();
        };
    }
}