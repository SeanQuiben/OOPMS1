/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.model.payroll;

import java.time.LocalDate;

public class LeaveRequest {
    
    // Define the possible states for a leave request
    public enum ApprovalStatus {
        PENDING, APPROVED, REJECTED
    }

    private final int employeeId;
    private final LeaveType type;
    private final LocalDate fromDate;
    private final LocalDate toDate;
    private final String reason; // mandatory
    
    // New fields for auditing and state tracking
    private ApprovalStatus status;
    private String processedBy;

    public LeaveRequest(int employeeId,
                        LeaveType type,
                        LocalDate fromDate,
                        LocalDate toDate,
                        String reason) {
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("Reason for leave is mandatory");
        }
        if (toDate.isBefore(fromDate)) {
            throw new IllegalArgumentException("To date cannot be before from date");
        }
        this.employeeId = employeeId;
        this.type = type;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.reason = reason.trim();
        
        // All new requests start as PENDING
        this.status = ApprovalStatus.PENDING; 
    }

    // --- Original Getters ---
    public int getEmployeeId() { return employeeId; }
    public LeaveType getType() { return type; }
    public LocalDate getFromDate() { return fromDate; }
    public LocalDate getToDate() { return toDate; }
    public String getReason() { return reason; }

    // --- New State-Changing Methods ---
    public void approve(String approverUsername) {
        this.status = ApprovalStatus.APPROVED;
        this.processedBy = approverUsername;
    }

    public void reject(String approverUsername) {
        this.status = ApprovalStatus.REJECTED;
        this.processedBy = approverUsername;
    }

    // --- New Getters for Status ---
    public ApprovalStatus getStatus() { return status; }
    public String getProcessedBy() { return processedBy; }
}
