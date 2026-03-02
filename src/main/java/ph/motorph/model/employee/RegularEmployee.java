/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.model.employee;

public class RegularEmployee extends Employee {

    public RegularEmployee(int employeeNumber,
                           String firstName,
                           String lastName,
                           EmployeeDetails details,
                           Position position,
                           Compensation compensation) {
        super(employeeNumber, firstName, lastName, details, position, compensation);
    }

    @Override
    public double calculateLeaveCredits() {
        // Example rule: 1.25 days per month
        return 1.25;
    }
}
