/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.model.payroll;

import java.time.Duration;
import java.time.LocalDateTime;

public class AttendanceRecord {
    private final int employeeId;
    private final LocalDateTime timeIn;
    private final LocalDateTime timeOut;

    public AttendanceRecord(int employeeId, LocalDateTime timeIn, LocalDateTime timeOut) {
        if (timeOut.isBefore(timeIn)) {
            throw new IllegalArgumentException("Time out cannot be before time in");
        }
        this.employeeId = employeeId;
        this.timeIn = timeIn;
        this.timeOut = timeOut;
    }

    public int getEmployeeId() { return employeeId; }
    public LocalDateTime getTimeIn() { return timeIn; }
    public LocalDateTime getTimeOut() { return timeOut; }

    public double getHoursWorked() {
        return Duration.between(timeIn, timeOut).toMinutes() / 60.0;
    }
}
