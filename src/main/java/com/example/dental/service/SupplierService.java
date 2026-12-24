package com.example.dental.service;
import java.util.List; import org.springframework.stereotype.Service;
import com.example.dental.model.Supplier; import com.example.dental.repo.*;
@Service
public class SupplierService {
private final SupplierRepo repo; private final SupplierMaterialRepo smRepo; private final AuditService audit;
public SupplierService(SupplierRepo r, SupplierMaterialRepo sm, AuditService au) { this.repo = r; this.smRepo = sm; this.audit = au; }
public List list(String q) { return (q != null && !q.isBlank()) ? repo.findByNameContainingIgnoreCaseOrContactPersonContainingIgnoreCase(q, q) : repo.findAllByOrderByNameAsc(); }
public Supplier get(Long id) { return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Поставщик не найден")); }
public Supplier create(Supplier s) { s = repo.save(s); audit.log("supplier_create", s); return s; }
public Supplier update(Long id, Supplier data) {
Supplier s = get(id); s.setName(data.getName()); s.setInn(data.getInn()); s.setContactPerson(data.getContactPerson());
s = repo.save(s); audit.log("supplier_update", s); return s;
}
public void delete(Long id) {
Supplier s = get(id);
if (!smRepo.findBySupplierId(id).isEmpty()) throw new IllegalArgumentException("Нельзя удалить поставщика: есть материалы");
audit.log("supplier_delete", s); repo.delete(s);
}
}