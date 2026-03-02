/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.dao;

import ph.motorph.model.employee.*;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

public class CsvEmployeeRepository implements EmployeeRepository {

    private final String filePath;
    private final Map<Integer, Employee> employeeMap = new HashMap<>();

    public CsvEmployeeRepository(String filePath) {
        this.filePath = filePath;
        loadFromCsv();
    }

    private void loadFromCsv() {
        employeeMap.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine(); // skip header
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",", -1);
                if (fields.length < 19) continue;

                int employeeNumber = Integer.parseInt(fields[0].trim());
                String lastName = fields[1].trim();
                String firstName = fields[2].trim();
                String birthdayStr = fields[3].trim();
                LocalDate birthday = LocalDate.parse(birthdayStr); // assumes ISO or adjust parsing

                String address = fields[4].trim();
                String phone = fields[5].trim();

                String sss = fields[6].trim();
                String philHealth = fields[7].trim();
                String tin = fields[8].trim();
                String pagIbig = fields[9].trim();

                String status = fields[10].trim();
                String positionTitle = fields[11].trim();
                String supervisorRaw = fields[12].trim();
                String supervisor = supervisorRaw.isEmpty() ? "None" : supervisorRaw;

                double basicSalary = parseDouble(fields[13]);
                double riceSubsidy = parseDouble(fields[14]);
                double phoneAllowance = parseDouble(fields[15]);
                double clothingAllowance = parseDouble(fields[16]);
                double semiGross = parseDouble(fields[17]);
                double hourlyRate = parseDouble(fields[18]);

                EmployeeDetails details = new EmployeeDetails(
                        birthday, address, phone, sss, tin, philHealth, pagIbig
                );
                Position position = new Position(positionTitle, status, supervisor);
                Compensation comp = new Compensation(
                        basicSalary, hourlyRate, riceSubsidy, phoneAllowance, clothingAllowance, semiGross
                );

                Employee employee;
                if ("Regular".equalsIgnoreCase(status)) {
                    employee = new RegularEmployee(employeeNumber, firstName, lastName, details, position, comp);
                } else {
                    employee = new ProbationaryEmployee(employeeNumber, firstName, lastName, details, position, comp);
                }

                employeeMap.put(employeeNumber, employee);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read employees CSV", e);
        }
    }

    private double parseDouble(String text) {
        try {
            return Double.parseDouble(text.replace(",", "").trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    @Override
    public Optional<Employee> findById(int employeeNumber) {
        return Optional.ofNullable(employeeMap.get(employeeNumber));
    }

    @Override
    public List<Employee> findAll() {
        return new ArrayList<>(employeeMap.values());
    }

    @Override
    public void save(Employee employee) {
        employeeMap.put(employee.getEmployeeNumber(), employee);
        writeAllToCsv();
    }

    @Override
    public void deleteById(int employeeNumber) {
        employeeMap.remove(employeeNumber);
        writeAllToCsv();
    }

    private void writeAllToCsv() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(String.join(",",
                    "Employee #", "Last Name", "First Name", "Birthday", "Address", "Phone Number",
                    "SSS #", "Philhealth #", "TIN #", "Pag-ibig #", "Status", "Position", "Immediate Supervisor",
                    "Basic Salary", "Rice Subsidy", "Phone Allowance", "Clothing Allowance",
                    "Gross Semi-monthly Rate", "Hourly Rate"));
            writer.newLine();

            List<Integer> ids = new ArrayList<>(employeeMap.keySet());
            Collections.sort(ids);

            for (Integer id : ids) {
                Employee e = employeeMap.get(id);
                EmployeeDetails d = e.getDetails();
                Position p = e.getPosition();
                Compensation c = e.getCompensation();

                String line = String.join(",",
                        String.valueOf(e.getEmployeeNumber()),
                        e.getLastName(),
                        e.getFirstName(),
                        d.getBirthday().toString(),
                        d.getAddress(),
                        d.getPhone(),
                        d.getSss(),
                        d.getPhilHealth(),
                        d.getTin(),
                        d.getPagIbig(),
                        p.getEmploymentStatus(),
                        p.getTitle(),
                        p.getImmediateSupervisor(),
                        String.valueOf(c.getBasicSalary()),
                        String.valueOf(c.getRiceSubsidy()),
                        String.valueOf(c.getPhoneAllowance()),
                        String.valueOf(c.getClothingAllowance()),
                        String.valueOf(c.getSemiMonthlyGross()),
                        String.valueOf(c.getHourlyRate())
                );
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to write employees CSV", e);
        }
    }
}
