/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.model.employee;

public class ProbationaryEmployee extends Employee {

    public ProbationaryEmployee(int employeeNumber,
                                String firstName,
                                String lastName,
                                EmployeeDetails details,
                                Position position,
                                Compensation compensation) {
        super(employeeNumber, firstName, lastName, details, position, compensation);
    }

    @Override
    public double calculateLeaveCredits() {
        return 0.0; // No leave accrual during probation
    }
}
