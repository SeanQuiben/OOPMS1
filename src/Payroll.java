import java.time.LocalDate;

public class Payroll {

    private double sss;
    private double philHealth;
    private double pagIbig;
    private double tax;
    private double netSalary;
    private double grossSalary;

    public void processPayroll(Employee employee, LocalDate fromDate, LocalDate toDate, double totalHours) {
        double hourlyRate = employee.getPay().getHourlyRate();
        if (hourlyRate <= 0) {
            hourlyRate = employee.getPay().calculateHourlyRate();
        }

        double basicSalary = employee.getPay().getBasicSalary();
        calculateGrossSalary(totalHours, hourlyRate);
        computeAllDeductions(basicSalary);
    }

    private void calculateGrossSalary(double totalHours, double hourlyRate) {
        this.grossSalary = totalHours * hourlyRate;
    }

    private void computeAllDeductions(double basicSalary) {
        sss = DeductionCalculator.computeSSS(basicSalary);
        philHealth = DeductionCalculator.computePhilHealth(basicSalary);
        pagIbig = DeductionCalculator.computePagIBIG(basicSalary);
        tax = DeductionCalculator.computeWithholdingTax(basicSalary);
        netSalary = grossSalary - (sss + philHealth + pagIbig + tax);
    }

    public double getSss() {

        return sss;
    }

    public double getPhilHealth() {

        return philHealth;
    }

    public double getPagIbig() {

        return pagIbig;
    }

    public double getTax() {

        return tax;
    }

    public double getNetSalary() {

        return netSalary;
    }

    public double getGrossSalary() {

        return grossSalary;
    }
}
