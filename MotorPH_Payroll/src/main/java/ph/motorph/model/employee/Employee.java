/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.model.employee;

public abstract class Employee {
    private final int employeeNumber;
    private final String firstName;
    private final String lastName;
    private final EmployeeDetails details;
    private final Position position;
    private final Compensation compensation;

    protected Employee(int employeeNumber,
                       String firstName,
                       String lastName,
                       EmployeeDetails details,
                       Position position,
                       Compensation compensation) {
        this.employeeNumber = employeeNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.details = details;
        this.position = position;
        this.compensation = compensation;
    }

    public int getEmployeeNumber() { return employeeNumber; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getFullName() { return firstName + " " + lastName; }

    public EmployeeDetails getDetails() { return details; }
    public Position getPosition() { return position; }
    public Compensation getCompensation() { return compensation; }

    public abstract double calculateLeaveCredits();
}
