package com.example.dental.repo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.dental.model.AuditLog;
public interface AuditLogRepo extends JpaRepository<AuditLog, Long> { List findTop200ByOrderByCreatedAtDesc(); }