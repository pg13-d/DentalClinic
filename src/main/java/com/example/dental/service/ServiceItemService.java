package com.example.dental.service;
import java.util.*; import org.springframework.stereotype.Service; import com.example.dental.model.ServiceItem; import com.example.dental.repo.*;
@Service
public class ServiceItemService {
private final ServiceItemRepo repo; private final AppointmentServiceItemRepo asiRepo; private final AuditService audit;
public ServiceItemService(ServiceItemRepo r, AppointmentServiceItemRepo a, AuditService au) { this.repo = r; this.asiRepo = a; this.audit = au; }
public List list(String q, String sort) {
var all = (q != null && !q.isBlank()) ? repo.findByNameContainingIgnoreCase(q) : repo.findAll();
var cmp = switch (sort == null ? "name" : sort) {
case "price_asc"  -> Comparator.comparing(ServiceItem::getPrice);
case "price_desc" -> Comparator.comparing(ServiceItem::getPrice).reversed();
case "duration"   -> Comparator.comparing(ServiceItem::getDurationMin);
default           -> Comparator.comparing(ServiceItem::getName, String.CASE_INSENSITIVE_ORDER);
};
all.sort(cmp); return all;
}
public ServiceItem get(Long id) { return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Услуга не найдена")); }
public ServiceItem create(ServiceItem s) { s = repo.save(s); audit.log("service_create", s); return s; }
public ServiceItem update(Long id, ServiceItem data) {
ServiceItem s = get(id); s.setName(data.getName()); s.setCategory(data.getCategory()); s.setPrice(data.getPrice()); s.setDurationMin(data.getDurationMin());
s = repo.save(s); audit.log("service_update", s); return s;
}
public void delete(Long id) {
ServiceItem s = get(id);
if (!asiRepo.findByServiceId(id).isEmpty()) throw new IllegalArgumentException("Нельзя удалить услугу: используется в приёмах");
audit.log("service_delete", s); repo.delete(s);
}
}