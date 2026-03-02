/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.model.payroll;

public interface DeductionStrategy {
    double computeSSS(double basicSalary);
    double computePhilHealth(double basicSalary);
    double computePagIbig(double basicSalary);
    double computeTax(double basicSalary);
}
