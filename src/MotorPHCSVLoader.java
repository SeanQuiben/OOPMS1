import java.util.*;
import utils.CSVUtils;

public class MotorPHCSVLoader {

    private Map<Integer, Employee> employeeMap = new HashMap<>();
    private String csvFilePath;

    public MotorPHCSVLoader(String filename) {
        this.csvFilePath = filename;
        loadEmployeesFromCSV(filename);
    }

    public void reload() {
        employeeMap.clear();
        loadEmployeesFromCSV(csvFilePath);
    }

    public Employee getEmployee(int employeeID) {
        return employeeMap.get(employeeID);
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employeeMap.values());
    }

    private void loadEmployeesFromCSV(String filename) {
        List<String[]> rows = CSVUtils.readCSV(filename);

        for (int i = 1; i < rows.size(); i++) {
            String[] fields = rows.get(i);

            if (fields.length < 18) {
                System.out.println("Skipping invalid row: " + Arrays.toString(fields));
                continue;
            }

            int employeeNumber = Integer.parseInt(fields[0].trim());

            // Person
            String firstName = fields[2].trim();
            String lastName = fields[1].trim();
            Person person = new Person(firstName, lastName);
            String birthday = fields[3].trim();

            // ContactInfo
            String address = fields[4].trim();
            String phone = fields[5].trim();
            ContactInfo contact = new ContactInfo(address, phone);

            // GovernmentID
            String sss = fields[6].trim();
            String philhealth = fields[7].trim();
            String tin = fields[8].trim();
            String pagibig = fields[9].trim();
            GovernmentID govID = new GovernmentID(sss, philhealth, pagibig, tin);

            // Employment
            String status = fields[10].trim();
            String positionTitle = fields[11].trim();
            String supervisorRaw = fields[12].trim();
            String supervisor = (supervisorRaw.equalsIgnoreCase("N/A") || supervisorRaw.isEmpty()) ? "None" : supervisorRaw;
            Job job = new Job(positionTitle, supervisor);

            // Compensation
            double basicSalary = tryParseDouble(fields[13]);
            double riceSubsidy = tryParseDouble(fields[14]);
            double phoneAllowance = tryParseDouble(fields[15]);
            double clothingAllowance = tryParseDouble(fields[16]);
            double semiGross = tryParseDouble(fields[17]);
            double hourlyRate = tryParseDouble(fields[18]);
            Compensation comp = new Compensation(basicSalary, riceSubsidy, phoneAllowance, clothingAllowance, semiGross,hourlyRate);

            // Build and store Employee
            Employee employee = new Employee(employeeNumber, person, birthday, contact, govID, status, job, comp);
            employeeMap.put(employeeNumber, employee);
        }
    }

    private double tryParseDouble(String value) {
        try {
            return Double.parseDouble(value.replace(",", "").trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
