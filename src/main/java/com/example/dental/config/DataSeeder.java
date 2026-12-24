package com.example.dental.config;
import java.math.BigDecimal;
import java.time.*;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.dental.model.*;
import com.example.dental.repo.*;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(RoleRepo roleRepo, UserRepo userRepo, DoctorRepo doctorRepo, PatientRepo patientRepo,
                           SupplierRepo supplierRepo, MaterialRepo materialRepo, ServiceItemRepo serviceRepo,
                           AppointmentRepo appointmentRepo, SupplierMaterialRepo smRepo,
                           AppointmentMaterialRepo amRepo, AppointmentServiceItemRepo asRepo, PasswordEncoder enc) {
        return args -> {
for (var r : List.of(new String[]{"admin","Полный доступ"}, new String[]{"manager","Менеджер"}, new String[]{"user","Пользователь"}, new String[]{"guest","Гость"})) {
if (roleRepo.findByName(r[0]).isEmpty()) roleRepo.save(new Role(r[0], r[1]));
}
makeUser(userRepo, roleRepo, enc, "admin", "admin12345", "admin", true);
makeUser(userRepo, roleRepo, enc, "manager", "manager12345", "manager", false);
makeUser(userRepo, roleRepo, enc, "user", "user12345", "user", false);
if (doctorRepo.count() > 0) return;
Doctor d1 = doctorRepo.save(new Doctor(null, "Иванов Иван Иванович", "ортодонт", LocalDate.of(2008, 3, 15), null));
Doctor d2 = doctorRepo.save(new Doctor(null, "Петрова Анна Сергеевна", "терапевт", LocalDate.of(2015, 8, 1), null));
Patient p1 = patientRepo.save(new Patient(null, "Кузнецов Артем Викторович", LocalDate.of(1985, 5, 12), "+7-900-111-22-33", "artem.k@mail.ru"));
Patient p2 = patientRepo.save(new Patient(null, "Лебедева Мария Дмитриевна", LocalDate.of(1990, 11, 23), "+7-900-222-33-44", "masha.l@yandex.ru"));
Supplier s1 = supplierRepo.save(new Supplier(null, "ООО МедТехСнаб", "7701234567", "Алексеев А.А."));
Material m1 = materialRepo.save(new Material(null, "Анестезия Ультракаин", "ампула", new BigDecimal("85.50")));
Material m2 = materialRepo.save(new Material(null, "Пломба", "шприц", new BigDecimal("1200.00")));
smRepo.save(new SupplierMaterial(s1, m1));
ServiceItem sv1 = serviceRepo.save(new ServiceItem(null, "Пломбирование", "терапия", new BigDecimal("1200.00"), 60, null));
ServiceItem sv2 = serviceRepo.save(new ServiceItem(null, "Чистка", "гигиена", new BigDecimal("850.00"), 30, null));
Appointment a1 = appointmentRepo.save(new Appointment(null, p1, d1, LocalDateTime.of(2024, 1, 15, 9, 0), "Боль в зубе", "Кариес", "Пломбирование"));
amRepo.save(new AppointmentMaterial(a1, m1, new BigDecimal("2")));
asRepo.save(new AppointmentServiceItem(a1, sv1, 1));
};
}
private void makeUser(UserRepo ur, RoleRepo rr, PasswordEncoder enc, String u, String p, String r, boolean adm) {
if (ur.findByUsername(u).isPresent()) return;
User user = new User(); user.setUsername(u); user.setFullName(u);
user.setPasswordHash(enc.encode(p)); user.setRole(rr.findByName(r).orElse(null)); user.setAdmin(adm);
ur.save(user);
}
}