package com.example.dental.service;
import java.util.List; import org.springframework.stereotype.Service;
import com.example.dental.model.Material; import com.example.dental.repo.*;
@Service
public class MaterialService {
private final MaterialRepo repo; private final AppointmentMaterialRepo amRepo; private final SupplierMaterialRepo smRepo; private final AuditService audit;
public MaterialService(MaterialRepo r, AppointmentMaterialRepo am, SupplierMaterialRepo sm, AuditService au) { this.repo = r; this.amRepo = am; this.smRepo = sm; this.audit = au; }
public List list(String q) { return (q != null && !q.isBlank()) ? repo.findByNameContainingIgnoreCase(q) : repo.findAllByOrderByNameAsc(); }
public Material get(Long id) { return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Материал не найден")); }
public Material create(Material m) { m = repo.save(m); audit.log("material_create", m); return m; }
public Material update(Long id, Material data) {
Material m = get(id); m.setName(data.getName()); m.setUnit(data.getUnit()); m.setPrice(data.getPrice());
m = repo.save(m); audit.log("material_update", m); return m;
}
public void delete(Long id) {
Material m = get(id);
if (!amRepo.findByMaterialId(id).isEmpty() || !smRepo.findByMaterialId(id).isEmpty()) throw new IllegalArgumentException("Нельзя удалить материал: используется");
audit.log("material_delete", m); repo.delete(m);
}
}