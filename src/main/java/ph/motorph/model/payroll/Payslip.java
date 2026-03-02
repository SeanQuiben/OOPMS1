/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.model.payroll;

import java.time.LocalDate;
import ph.motorph.model.employee.Employee;

public class Payslip {
    private final Employee employee;
    private final LocalDate periodFrom;
    private final LocalDate periodTo;
    private final double grossSemiMonthlyRate;
    private final double grossPay;
    private final double sss;
    private final double philHealth;
    private final double pagIbig;
    private final double tax;
    private final double netPay;

    public Payslip(Employee employee,
                   LocalDate periodFrom,
                   LocalDate periodTo,
                   double grossSemiMonthlyRate,
                   double grossPay,
                   double sss,
                   double philHealth,
                   double pagIbig,
                   double tax,
                   double netPay) {
        this.employee = employee;
        this.periodFrom = periodFrom;
        this.periodTo = periodTo;
        this.grossSemiMonthlyRate = grossSemiMonthlyRate;
        this.grossPay = grossPay;
        this.sss = sss;
        this.philHealth = philHealth;
        this.pagIbig = pagIbig;
        this.tax = tax;
        this.netPay = netPay;
    }

    public Employee getEmployee() { return employee; }
    public LocalDate getPeriodFrom() { return periodFrom; }
    public LocalDate getPeriodTo() { return periodTo; }
    public double getGrossSemiMonthlyRate() { return grossSemiMonthlyRate; }
    public double getGrossPay() { return grossPay; }
    public double getSss() { return sss; }
    public double getPhilHealth() { return philHealth; }
    public double getPagIbig() { return pagIbig; }
    public double getTax() { return tax; }
    public double getNetPay() { return netPay; }
}
