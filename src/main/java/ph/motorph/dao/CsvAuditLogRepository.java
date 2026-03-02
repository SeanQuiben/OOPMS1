/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ph.motorph.dao;

import ph.motorph.model.audit.AuditLog;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;

public class CsvAuditLogRepository implements AuditLogRepository {
    
    // Adjust this file path depending on how your NetBeans project directory is set up
    private static final String AUDIT_LOG_FILE = "src/main/resources/AuditLogs.csv"; 

    @Override
    public void save(AuditLog log) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(AUDIT_LOG_FILE, true))) {
            
            String formattedTime = log.getTimestamp().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            
            writer.printf("%s,%d,%s,%s,%s,\"%s\"%n",
                    log.getLogId(),
                    log.getTargetEmployeeId(),
                    log.getAction(),
                    log.getPerformedBy(),
                    formattedTime,
                    log.getDetails()
            );
            
        } catch (IOException e) {
            System.err.println("Database Error: Failed to write audit log to CSV. " + e.getMessage());
        }
    }
}