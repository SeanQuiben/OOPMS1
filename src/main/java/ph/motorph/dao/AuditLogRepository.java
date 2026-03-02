/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.dao;

import ph.motorph.model.audit.AuditLog;

public interface AuditLogRepository {
    void save(AuditLog log);
}
