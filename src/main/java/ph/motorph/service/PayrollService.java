/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.service;

import java.time.LocalDate;
import ph.motorph.dao.EmployeeRepository;
import ph.motorph.model.employee.Compensation;
import ph.motorph.model.employee.Employee;
import ph.motorph.model.payroll.DeductionStrategy;
import ph.motorph.model.payroll.PayPeriod;
import ph.motorph.model.payroll.Payslip;

public class PayrollService {

    private final EmployeeRepository employeeRepository;
    private final DeductionStrategy deductionStrategy;

    public PayrollService(EmployeeRepository employeeRepository,
                          DeductionStrategy deductionStrategy) {
        this.employeeRepository = employeeRepository;
        this.deductionStrategy = deductionStrategy;
    }

    // Overload 1: standard payroll
    public Payslip generatePayslip(int empId,
                                   LocalDate from,
                                   LocalDate to,
                                   double totalHoursWorked) {
        return generatePayslip(empId, from, to, totalHoursWorked, null);
    }

    // Overload 2: with PayPeriod
    public Payslip generatePayslip(int empId,
                                   LocalDate from,
                                   LocalDate to,
                                   double totalHoursWorked,
                                   PayPeriod period) {
        Employee employee = employeeRepository.findById(empId)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found: " + empId));

        Compensation comp = employee.getCompensation();
        double hourlyRate = comp.getHourlyRate();
        double basicSalary = comp.getBasicSalary();

        double gross = totalHoursWorked * hourlyRate;

        double sss = deductionStrategy.computeSSS(basicSalary);
        double phil = deductionStrategy.computePhilHealth(basicSalary);
        double pagIbig = deductionStrategy.computePagIbig(basicSalary);
        double tax = deductionStrategy.computeTax(basicSalary);
        double net = gross - (sss + phil + pagIbig + tax);

        double grossSemiRate = comp.getSemiMonthlyGross();

        return new Payslip(employee, from, to, grossSemiRate, gross, sss, phil, pagIbig, tax, net);
    }
}
