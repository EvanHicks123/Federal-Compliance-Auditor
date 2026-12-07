package repository;

import model.AuditLogEntry;

import java.util.UUID;

public interface AuditLogRepository extends JpaRepository<AuditLogEntry, UUID>{
}
