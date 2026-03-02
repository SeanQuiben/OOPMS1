/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.service;

import ph.motorph.model.auth.User;
import ph.motorph.model.auth.Role; 
import ph.motorph.model.payroll.LeaveRequest;
import ph.motorph.model.audit.AuditLog;
import ph.motorph.dao.AuditLogRepository;

public class LeaveManagementService {

    private final AuditLogRepository auditLogRepository;

    // The DAO is injected via the constructor
    public LeaveManagementService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void processLeaveApproval(LeaveRequest request, User approver, boolean isApproved) {
        
        // 1. RBAC Verification
        boolean hasAccess = false;
        
        // Loop through the ArrayList of roles
        for (Role role : approver.getRoles()){
            if(role.hasPermission("CAN_APPROVE_LEAVE")){
                hasAccess = true;
                break;
            }
        }
        
        if(!hasAccess){
            throw new SecurityException("Access Denied: User '" + approver.getUsername() + "' does not have permission to process leaves");
        }

        // 2. State Update
        String actionTaken;
        if (isApproved) {
            request.approve(approver.getUsername());
            actionTaken = "LEAVE_APPROVED";
        } else {
            request.reject(approver.getUsername());
            actionTaken = "LEAVE_REJECTED";
        }

        // 3. Object Creation
        String details = "Processed " + request.getType() + " from " + request.getFromDate() + " to " + request.getToDate();
        AuditLog log = new AuditLog(
            generateLogId(),
            request.getEmployeeId(),
            actionTaken,
            approver.getUsername(),
            details
        );

        // 4. Data Persistence (Delegated to DAO)
        auditLogRepository.save(log);
    }

    private String generateLogId() {
        return "LOG-" + System.currentTimeMillis();
    }
}