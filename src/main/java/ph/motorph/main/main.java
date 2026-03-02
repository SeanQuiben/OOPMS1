/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.main;

import ph.motorph.dao.InMemoryEmployeeRepository;
import ph.motorph.model.employee.*;
import ph.motorph.model.payroll.DefaultDeductionStrategy;
import ph.motorph.model.payroll.PayPeriod;
import ph.motorph.service.EmployeeDirectory;
import ph.motorph.service.PayrollService;

import java.time.LocalDate;

public class main {
    public static void main(String[] args) {
        // Setup repository and services
        InMemoryEmployeeRepository repo = new InMemoryEmployeeRepository();
        EmployeeDirectory directory = new EmployeeDirectory(repo);
        PayrollService payrollService = new PayrollService(repo, new DefaultDeductionStrategy());

        // Seed one regular employee
        EmployeeDetails details = new EmployeeDetails(
                LocalDate.of(1990, 1, 1),
                "123 Main St",
                "0917-000-0000",
                "00-0000000-0",
                "000-000-000-000",
                "123456789012",
                "123456789012"
        );
        Position position = new Position("Developer", "Regular", "Doe, Jane");
        Compensation comp = new Compensation(
                50000.0, // basic
                300.0,   // hourly
                1500.0,  // rice
                1000.0,  // phone
                1000.0,  // clothing
                25000.0  // semi-monthly
        );
        Employee emp = new RegularEmployee(1001, "Manuel III", "Garcia", details, position, comp);
        directory.saveEmployee(emp);

        // Compute payslip
        LocalDate from = LocalDate.of(2024, 6, 1);
        LocalDate to = LocalDate.of(2024, 6, 15);
        double hoursWorked = 80.0;

        var payslip = payrollService.generatePayslip(
                emp.getEmployeeNumber(), from, to, hoursWorked, PayPeriod.FIRST_HALF);

        System.out.println("Net pay for " + emp.getFullName() + ": " + payslip.getNetPay());
    }
}
