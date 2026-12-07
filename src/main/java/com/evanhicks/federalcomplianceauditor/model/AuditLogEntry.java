package model;



import java.time.Instant;
import java.util.List;

public class AuditLogEntry {
    AuditEventType auditEventType;
    String systemId;
    String actor;
    String details;
    Instant timestamp;
    List<GradingResult> gradingResults;
    String previousHash;
    String currentHash;
    String overriddenBy;
    String overrideReason;
}
