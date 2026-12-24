package com.example.dental.model;
import java.time.LocalDateTime; import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "audit_log") @Getter @Setter @NoArgsConstructor
public class AuditLog {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
@ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "user_id") private User user;
@Column(nullable = false, length = 50) private String action;
@Column(name = "object_repr", length = 255) private String objectRepr;
@Column(name = "created_at") private LocalDateTime createdAt = LocalDateTime.now();
}