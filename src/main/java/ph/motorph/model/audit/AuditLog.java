/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.model.audit;

import java.time.LocalDateTime;

public class AuditLog {
    private final String logId;
    private final int targetEmployeeId;
    private final String action;
    private final String performedBy;
    private final LocalDateTime timestamp;
    private final String details;

    public AuditLog(String logId, int targetEmployeeId, String action, String performedBy, String details) {
        this.logId = logId;
        this.targetEmployeeId = targetEmployeeId;
        this.action = action;
        this.performedBy = performedBy;
        this.timestamp = LocalDateTime.now();
        this.details = details;
    }

    // Getters
    public String getLogId() { return logId; }
    public int getTargetEmployeeId() { return targetEmployeeId; }
    public String getAction() { return action; }
    public String getPerformedBy() { return performedBy; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getDetails() { return details; }
}
