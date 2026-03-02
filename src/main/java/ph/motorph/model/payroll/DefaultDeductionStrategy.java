/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.model.payroll;

public class DefaultDeductionStrategy implements DeductionStrategy {

    @Override
    public double computeSSS(double basicSalary) {
        if (basicSalary < 3250) return 135.00;
        if (basicSalary >= 24750) return 1125.00;
        int bracket = (int) ((basicSalary - 3250) / 500);
        return 157.50 + bracket * 22.50;
    }

    @Override
    public double computePhilHealth(double basicSalary) {
        double rate = 0.03;
        double employeeShareRate = rate / 2.0;
        if (basicSalary < 10000) basicSalary = 10000;
        if (basicSalary > 60000) basicSalary = 60000;
        return basicSalary * employeeShareRate;
    }

    @Override
    public double computePagIbig(double basicSalary) {
        double rate = (basicSalary <= 1500) ? 0.01 : 0.02;
        double contribution = basicSalary * rate;
        return Math.min(contribution, 100.00);
    }

    @Override
    public double computeTax(double basicSalary) {
        if (basicSalary <= 20833) return 0.0;
        else if (basicSalary < 33333) return (basicSalary - 20833) * 0.20;
        else if (basicSalary < 66667) return 2500 + (basicSalary - 33333) * 0.25;
        else if (basicSalary < 166667) return 10833 + (basicSalary - 66667) * 0.30;
        else if (basicSalary < 666667) return 40833.33 + (basicSalary - 166667) * 0.32;
        else return 200833.33 + (basicSalary - 666667) * 0.35;
    }
}
