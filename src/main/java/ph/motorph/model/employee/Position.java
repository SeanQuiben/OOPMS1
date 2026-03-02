/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.model.employee;

public class Position {
    private String title;
    private String employmentStatus; // "Regular", "Probationary", etc.
    private String immediateSupervisor;

    public Position(String title, String employmentStatus, String immediateSupervisor) {
        this.title = title;
        this.employmentStatus = employmentStatus;
        this.immediateSupervisor = immediateSupervisor;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getEmploymentStatus() { return employmentStatus; }
    public void setEmploymentStatus(String employmentStatus) { this.employmentStatus = employmentStatus; }

    public String getImmediateSupervisor() { return immediateSupervisor; }
    public void setImmediateSupervisor(String immediateSupervisor) {
        this.immediateSupervisor = immediateSupervisor;
    }
}
