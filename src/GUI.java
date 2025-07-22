///Main GUI Interface
/// Launched when username and password are correct
/// Finds Employee number, View, Edit, Delete and Add
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.io.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class GUI extends JFrame {
    private JPanel main;
    private JRadioButton btn15;
    private JRadioButton btn30;
    private JTextArea txtPayslip;
    private JTable tblEmployees;
    private JButton btnViewEmployee;
    private JButton btnUpdateEmp;
    private JButton btnAddEmployee;
    private JButton btnDeleteEmp;
    private JTextField lastNameText;
    private JTextField firstNameText;
    private JTextField birthdayText;
    private JTextField addressText;
    private JTextField phoneText;
    private JTextField SSSText;
    private JTextField philHealthText;
    private JLabel lastNameLabel;
    private JLabel firstNameLabel;
    private JLabel birthdayLabel;
    private JLabel addressLabel;
    private JLabel phoneNumberLabel;
    private JLabel SSSLabel;
    private JLabel philHealthLabel;
    private JTextField TINText;
    private JLabel TINLabel;
    private JLabel pagIBIGLabel;
    private JTextField pagIBIGText;
    private JTextField statusText;
    private JLabel statusLabel;
    private JLabel positionLabel;
    private JTextField positionText;
    private JTextField immediateSupervisorText;
    private JLabel immediateSupervisorLabel;
    private JTextField basicSalaryText;
    private JLabel basicSalaryLabel;
    private JTextField riceSubsidyText;
    private JLabel riceSubsidyLabel;
    private JLabel phoneAllowanceLabel;
    private JTextField phoneAllowanceText;
    private JTextField clothingAllowanceText;
    private JLabel clothingAllowanceLabel;
    private JTextField grossSemiMonthlyRateText;
    private JLabel grossSemiMonthlyRateLabel;
    private JTextField hourlyRateText;
    private JLabel hourlyRateLabel;
    private JButton btnSaveChanges;
    private JButton searchButton;
    private JTextField txtempNum;
    private JComboBox cmbmonth;
    private JLabel lblempNum;
    private JTextArea empDetailstxt;
    private JComboBox cmbStatus;
    private JComboBox cmbPosition;
    private JComboBox cmbSupervisor;

    private Employee currentlySelectedEmployee;
    private MotorPHCSVLoader csvLoader = new MotorPHCSVLoader("src/EmployeeDetails.csv");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    //Constructor
    public GUI() {
        //Set up the main frame properties
        setTitle("MotorPH Payroll System");
        setContentPane(main);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1300, 650);
        setLocationRelativeTo(null);

        //initialize and load data for the employee table
        initializeEmployeeTable();
        refreshEmployeeTable();
        Attendance.loadAttendanceFromCSV();
        cmbStatus.setEnabled(false);
        cmbPosition.setEnabled(false);
        cmbSupervisor.setEnabled(false);

        //No selection
        cmbStatus.setSelectedIndex(-1);
        cmbPosition.setSelectedIndex(-1);
        cmbSupervisor.setSelectedIndex(-1);

        populateSupervisorDropdown();

        //Disable update and delete buttons by default
        btnUpdateEmp.setEnabled(false);
        btnDeleteEmp.setEnabled(false);

        // Add listeners for buttons
        addListeners();

        //Select only one pay period
        ButtonGroup payPeriodGroup = new ButtonGroup();
        payPeriodGroup.add(btn15);
        payPeriodGroup.add(btn30);

        // Search button logic and generate payslip as per CR1
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Validate input for employee number
                    String empNumText = txtempNum.getText().trim();
                    if (empNumText.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please enter Employee Number.");
                        return;
                    }
                    // Look employee id
                    int empId = Integer.parseInt(empNumText);
                    Employee employee = csvLoader.getEmployee(empId);

                    if (employee == null) {
                        empDetailstxt.setText(""); // Clear previous info
                        JOptionPane.showMessageDialog(null, "Employee ID not found.");
                        return;
                    }
                    // Show basic employee info in the side text area
                    empDetailstxt.setText(
                                    "Last Name: " + employee.getName().getLastName() + "\n" +
                                    "First Name: " + employee.getName().getFirstName() + "\n" +
                                    "Birthday: " + employee.getBirthday()
                    );
                } catch (NumberFormatException nfe) {
                    JOptionPane.showMessageDialog(null, "Invalid Employee Number format. Please enter numbers only.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });
    }
    private void populateSupervisorDropdown() {
        cmbSupervisor.removeAllItems();
        Set<String> supervisors = new HashSet<>();
        for (Employee emp : csvLoader.getAllEmployees()) {
            String fullName = emp.getName().getLastName() + "," + emp.getName().getFirstName();
            supervisors.add(fullName);
        }
        for (String supervisor : supervisors) {
            cmbSupervisor.addItem(supervisor);
        }
    }
    // Adds action listeners for view, update, add and delete buttons
    private void addListeners() {
        // Open new window for selected employee as per CR2 number 2
        btnViewEmployee.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = tblEmployees.getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(null, "Please select an employee.");
                    return;
                }
                int empId = (int) tblEmployees.getValueAt(row, 0);
                Employee emp = csvLoader.getEmployee(empId);
                if (emp != null) {
                    new ViewEmployeeFrame(emp);
                }
            }
        });
        // Populate form fields for editing selected employee as per CR3 number 2
        btnUpdateEmp.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (currentlySelectedEmployee == null) {
                    JOptionPane.showMessageDialog(null, "No employee selected to update.");
                    return;
                }
                try {
                    updateEmployeeObject(currentlySelectedEmployee);
                    updateEmployeeInCSV(currentlySelectedEmployee);
                    JOptionPane.showMessageDialog(null, "Employee updated successfully!");
                    refreshEmployeeTable();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error saving changes: " + ex.getMessage());
                }
            }
        });
        // Open new window to add a new employee as per CR2 number 5
        btnAddEmployee.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                NewEmployeeCallback callback = new NewEmployeeCallback() {
                    public void onEmployeeAdded() {
                        csvLoader = new MotorPHCSVLoader("src/EmployeeDetails.csv");
                        refreshEmployeeTable();
                    }
                };
                new NewEmployee(tblEmployees, callback); // pass table and callback
            }
        });
        // Delete selected employee from the csv file as per CR3 number 3
        btnDeleteEmp.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = tblEmployees.getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(null, "Please select an employee to delete.");
                    return;
                }
                int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this employee?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm != JOptionPane.YES_OPTION) return;

                int empID = (int) tblEmployees.getValueAt(row, 0);
                deleteEmployeeFromCSV(empID);
                refreshEmployeeTable();
                JOptionPane.showMessageDialog(null, "Employee deleted successfully.");
            }
        });
    }

    // Fills the form fields with the selected employee data
    private void populateEmployeeFields(Employee emp) {
        populateSupervisorDropdown(); // always refresh combo box options

        lastNameText.setText(emp.getName().getLastName());
        firstNameText.setText(emp.getName().getFirstName());
        birthdayText.setText(emp.getBirthday());
        addressText.setText(emp.getContact().getAddress());
        phoneText.setText(emp.getContact().getPhone());
        SSSText.setText(emp.getGovernmentId().getSss());
        philHealthText.setText(emp.getGovernmentId().getPhilhealth());
        TINText.setText(emp.getGovernmentId().getTin());
        pagIBIGText.setText(emp.getGovernmentId().getPagibig());
        cmbStatus.setSelectedItem(emp.getStatus());
        cmbPosition.setSelectedItem(emp.getPosition().getPosition());

        String supervisorName = emp.getPosition().getSupervisor();
        boolean found = false;
        for (int i = 0; i < cmbSupervisor.getItemCount(); i++) {
            String item = (String) cmbSupervisor.getItemAt(i);
            if (item.equalsIgnoreCase(supervisorName)) {
                cmbSupervisor.setSelectedIndex(i);
                found = true;
                break;
            }
        }
        if (!found) {
            cmbSupervisor.addItem(supervisorName); // dynamically add missing supervisor
            cmbSupervisor.setSelectedItem(supervisorName);
        }

        basicSalaryText.setText(String.valueOf(emp.getPay().getBasicSalary()));
        riceSubsidyText.setText(String.valueOf(emp.getPay().getRiceSubsidy()));
        phoneAllowanceText.setText(String.valueOf(emp.getPay().getPhoneAllowance()));
        clothingAllowanceText.setText(String.valueOf(emp.getPay().getClothingAllowance()));
        grossSemiMonthlyRateText.setText(String.valueOf(emp.getPay().getSemiGross()));
        hourlyRateText.setText(String.format("%.2f", emp.getPay().getHourlyRate()));
    }

    // Updates the selected employee object with form field values
    private void updateEmployeeObject(Employee emp) {
        emp.getName().setLastName(lastNameText.getText().trim());
        emp.getName().setFirstName(firstNameText.getText().trim());
        emp.setBirthday(birthdayText.getText().trim());
        emp.getContact().setAddress(addressText.getText().trim());
        emp.getContact().setPhone(phoneText.getText().trim());
        emp.getGovernmentId().setSss(SSSText.getText().trim());
        emp.getGovernmentId().setPhilhealth(philHealthText.getText().trim());
        emp.getGovernmentId().setTin(TINText.getText().trim());
        emp.getGovernmentId().setPagibig(pagIBIGText.getText().trim());
        emp.setStatus((String) cmbStatus.getSelectedItem());
        emp.getPosition().setPosition((String) cmbPosition.getSelectedItem());
        emp.getPosition().setSupervisor((String) cmbSupervisor.getSelectedItem());
        emp.getPay().setBasicSalary(Double.parseDouble(basicSalaryText.getText().trim()));
        emp.getPay().setRiceSubsidy(Double.parseDouble(riceSubsidyText.getText().trim()));
        emp.getPay().setPhoneAllowance(Double.parseDouble(phoneAllowanceText.getText().trim()));
        emp.getPay().setClothingAllowance(Double.parseDouble(clothingAllowanceText.getText().trim()));
        emp.getPay().setSemiGross(Double.parseDouble(grossSemiMonthlyRateText.getText().trim()));
    }

    // Writes updated employee information to the CSV file
    private void updateEmployeeInCSV(Employee updatedEmployee) throws IOException {
        List<Employee> allEmployees = csvLoader.getAllEmployees();
        List<String[]> data = new ArrayList<>();

        // CSV Header
        data.add(new String[]{
                "Employee #", "Last Name", "First Name", "Birthday", "Address", "Phone Number",
                "SSS #", "Philhealth #", "TIN #", "Pag-ibig #", "Status", "Position", "Immediate Supervisor",
                "Basic Salary", "Rice Subsidy", "Phone Allowance", "Clothing Allowance",
                "Gross Semi-monthly Rate", "Hourly Rate"
        });

        for (Employee emp : allEmployees) {
            if (emp.getEmployeeNumber() == updatedEmployee.getEmployeeNumber()) {
                emp = updatedEmployee;
            }

            data.add(new String[]{
                    String.valueOf(emp.getEmployeeNumber()),
                    emp.getName().getLastName(),
                    emp.getName().getFirstName(),
                    emp.getBirthday(),
                    emp.getContact().getAddress(),
                    emp.getContact().getPhone(),
                    emp.getGovernmentId().getSss(),
                    emp.getGovernmentId().getPhilhealth(),
                    emp.getGovernmentId().getTin(),
                    emp.getGovernmentId().getPagibig(),
                    emp.getStatus(),
                    emp.getPosition().getPosition(),
                    emp.getPosition().getSupervisor(),
                    String.format("%.2f", emp.getPay().getBasicSalary()),
                    String.format("%.2f", emp.getPay().getRiceSubsidy()),
                    String.format("%.2f", emp.getPay().getPhoneAllowance()),
                    String.format("%.2f", emp.getPay().getClothingAllowance()),
                    String.format("%.2f", emp.getPay().getSemiGross()),
                    String.format("%.2f", emp.getPay().getHourlyRate())
            });
        }

        utils.CSVUtils.writeAll("src/EmployeeDetails.csv", data);
    }
    // Ignores special characters in csv (commas or quotes)
    private String escapeCSV(String value) {
        if (value.contains(",") || value.contains("\"")) {
            value = value.replace("\"", "\"\"");
            return "\"" + value + "\"";
        }
        return value;
    }
    // Initializes the employee table with headers and disables editing
    private void initializeEmployeeTable() {
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Employee Number", "Last Name", "First Name", "SSS Number", "PhilHealth Number", "TIN", "Pag-IBIG Number"}, 0
        ) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblEmployees.setModel(model);
        tblEmployees.getSelectionModel().addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int row = tblEmployees.getSelectedRow();
                    boolean isRowSelected = row != -1;

                    btnUpdateEmp.setEnabled(isRowSelected);
                    btnDeleteEmp.setEnabled(isRowSelected);

                    if (isRowSelected) {
                        int empId = (int) tblEmployees.getValueAt(row, 0);
                        Employee emp = csvLoader.getEmployee(empId);
                        if (emp != null) {
                            populateEmployeeFields(emp);
                            currentlySelectedEmployee = emp;
                            cmbStatus.setEnabled(true);
                            cmbPosition.setEnabled(true);
                            cmbSupervisor.setEnabled(true);
                        }
                    }
                }
            }
        });
    }
    // Reloads all employee data and updates the table display
    private void refreshEmployeeTable() {
        csvLoader = new MotorPHCSVLoader("src/EmployeeDetails.csv");
        List<Employee> employees = csvLoader.getAllEmployees();

        DefaultTableModel model = (DefaultTableModel) tblEmployees.getModel();
        model.setRowCount(0);

        for (Employee emp : employees) {
            model.addRow(new Object[]{
                    emp.getEmployeeNumber(),
                    emp.getName().getLastName(),
                    emp.getName().getFirstName(),
                    emp.getGovernmentId().getSss(),
                    emp.getGovernmentId().getPhilhealth(),
                    emp.getGovernmentId().getTin(),
                    emp.getGovernmentId().getPagibig()
            });
        }

        tblEmployees.clearSelection();
        btnUpdateEmp.setEnabled(false);
        btnDeleteEmp.setEnabled(false);
        populateSupervisorDropdown();
    }
    // Removes an employee from the CSV based on their employee ID
    private void deleteEmployeeFromCSV(int empID) {
        String filePath = "src/EmployeeDetails.csv";
        StringBuilder newContent = new StringBuilder();

        try (Scanner scanner = new Scanner(new File(filePath))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] columns = line.split(",");
                if (columns.length > 0) {
                    try {
                        int currentID = Integer.parseInt(columns[0].trim());
                        if (currentID == empID) continue;
                    } catch (NumberFormatException ignored) {}
                }
                newContent.append(line).append("\n");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error reading file: " + e.getMessage());
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(newContent.toString());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error writing file: " + e.getMessage());
        }
    }

    // Callback interface for notifying when a new employee is added
    public interface NewEmployeeCallback {
        void onEmployeeAdded();
    }
    // Callback interface for notifying when an employee is updated
    public interface UpdateEmployeeCallback {
        void onEmployeeUpdated();
    }
}
