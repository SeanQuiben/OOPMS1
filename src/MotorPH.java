import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class MotorPH {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    /**
    public static void main(String[] args) {
        Attendance.loadAttendanceFromCSV();
        Scanner scanner = new Scanner(System.in);
        MotorPHCSVLoader csvLoader = new MotorPHCSVLoader("src/EmployeeDetails.csv");

        System.out.println("Welcome to MotorPH Payroll System!");

        System.out.print("Enter Employee ID: ");
        int inputID = scanner.nextInt();
        scanner.nextLine();

        Employee employee = csvLoader.getEmployee(inputID);
        if (employee == null) {
            System.out.println("Employee ID not found.");
            return;
        }

        System.out.print("Enter Month (Jun, Jul, Aug, Sep, Oct, Nov, Dec): ");
        String monthInput = scanner.nextLine().trim().toLowerCase();
        int monthNumber = Attendance.convertMonthToNumber(monthInput);
        if (monthNumber == -1) {
            System.out.println("Invalid month entered.");
            return;
        }

        System.out.println("Select Pay Coverage:\n1 - Day 1 to 15\n2 - Day 16 to end of month");
        System.out.print("Enter option (1 or 2): ");
        int coverage = scanner.nextInt();

        LocalDate[] range = Attendance.getPayPeriod(2024, monthNumber, coverage);
        if (range == null) {
            System.out.println("Invalid coverage option.");
            return;
        }

        LocalDate fromDate = range[0];
        LocalDate toDate = range[1];

        double totalHours = Attendance.getTotalWorkHours(inputID, fromDate, toDate);

        Payroll payroll = new Payroll();
        payroll.processPayroll(employee,fromDate, toDate, totalHours);
        printPayslip(employee, fromDate, toDate, payroll, totalHours);

        scanner.close();
    }

    private static void printPayslip(Employee employee, LocalDate from, LocalDate to, Payroll payroll, double hours) {
        System.out.println("\n======= PAYSLIP =======");
        System.out.printf("Employee #: %d\n", employee.getEmployeeNumber());
        System.out.printf("Last Name: %s\n", employee.getName().getLastName());
        System.out.printf("First Name: %s\n", employee.getName().getFirstName());
        System.out.printf("Birthday: %s\n", employee.getBirthday());
        System.out.printf("Pay Period: %s to %s\n", from.format(DATE_FORMATTER), to.format(DATE_FORMATTER));
        System.out.printf("Total Hours Worked: %.2f\n", hours);
        System.out.printf("Gross Salary: %.2f\n", payroll.getGrossSalary());
        System.out.println("--- Deductions ---");
        System.out.printf("SSS: %.2f\n", payroll.getSss());
        System.out.printf("PhilHealth: %.2f\n", payroll.getPhilHealth());
        System.out.printf("Pag-IBIG: %.2f\n", payroll.getPagIbig());
        System.out.printf("Tax: %.2f\n", payroll.getTax());
        System.out.printf("Total Deductions: %.2f\n",
                payroll.getSss() + payroll.getPhilHealth() + payroll.getPagIbig() + payroll.getTax());
        System.out.printf("Net Salary: %.2f\n", payroll.getNetSalary());
        System.out.println("========================");
    }
     **/
}
