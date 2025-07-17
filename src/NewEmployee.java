import utils.CSVUtils;
import utils.ValidationUtils;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class NewEmployee extends JFrame {
    private JPanel NewEmpPanel;
    private JLabel lblNewEmployee;
    private JLabel lblLastName;
    private JTextField txtLastName;
    private JLabel lblFirstName;
    private JTextField txtFirstName;
    private JLabel lblBirthday;
    private JTextField txtBirthday;
    private JLabel lblAddress;
    private JTextField txtAddress;
    private JLabel lblPhoneNumber;
    private JTextField txtPhoneNumber;
    private JLabel lblSss;
    private JTextField txtSss;
    private JLabel lblPhilHealthNumber;
    private JTextField txtPhilHealthNumber;
    private JLabel lblTin;
    private JTextField txtTIN;
    private JLabel lblPagIBIGNumber;
    private JTextField txtPagIBIG;
    private JLabel lblStatus;
    private JComboBox cmbStatus;
    private JLabel lblPosition;
    private JComboBox cmbPosition;
    private JLabel lblSupervisor;
    private JLabel lblBasicSalary;
    private JTextField txtBasicSalary;
    private JLabel lblRiceSubsidy;
    private JTextField txtRiceSubsidy;
    private JLabel lblPhoneAllowance;
    private JTextField txtPhoneAllowance;
    private JLabel lblClothingAllowance;
    private JTextField txtClothingAllowance;
    private JLabel lblSemiGross;
    private JTextField txtSemiGross;
    private JLabel lblHourlyRate;
    private JTextField txtHourlyRate;
    private JButton btnAddEmployee;
    private JButton btnCancel;
    private JComboBox cmbSupervisor;

    private GUI.NewEmployeeCallback callback;

    public NewEmployee(JTable employeeTable, GUI.NewEmployeeCallback callback) {
        this.callback = callback;
        initializeFrame(employeeTable);
    }

    private void initializeFrame(JTable employeeTable) {
        setTitle("Add New Employee");
        setContentPane(NewEmpPanel);
        setSize(500, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        populateSupervisors();
        setVisible(true);

        btnAddEmployee.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (!validateFields()) return;

                    DefaultTableModel model = (DefaultTableModel) employeeTable.getModel();
                    int newEmployeeID = getNextEmployeeID(model);

                    Object[] newRow = {
                            newEmployeeID,
                            txtLastName.getText().trim(),
                            txtFirstName.getText().trim(),
                            txtBirthday.getText().trim(),
                            txtAddress.getText().trim(),
                            txtPhoneNumber.getText().trim(),
                            txtSss.getText().trim(),
                            txtPhilHealthNumber.getText().trim(),
                            txtTIN.getText().trim(),
                            txtPagIBIG.getText().trim(),
                            cmbStatus.getSelectedItem().toString(),
                            cmbPosition.getSelectedItem().toString(),
                            cmbSupervisor.getSelectedItem().toString(),
                            txtBasicSalary.getText().trim(),
                            txtRiceSubsidy.getText().trim(),
                            txtPhoneAllowance.getText().trim(),
                            txtClothingAllowance.getText().trim(),
                            txtSemiGross.getText().trim(),
                            txtHourlyRate.getText().trim()
                    };

                    CSVUtils.appendRow("src/EmployeeDetails.csv", newRow);
                    JOptionPane.showMessageDialog(NewEmployee.this, "New employee added successfully!");

                    if (callback != null) callback.onEmployeeAdded();
                    dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(NewEmployee.this, "Error: " + ex.getMessage());
                    ex.printStackTrace();
                }
            }
        });

        btnCancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
    private void populateSupervisors() {
        Set<String> supervisorSet = new LinkedHashSet<>();
        List<String[]> allRows = CSVUtils.readCSV("src/EmployeeDetails.csv");

        for (int i = 1; i < allRows.size(); i++) { //To skip headers
            String[] row = allRows.get(i);
            if (row.length > 12) {
                String supervisor = row[12].trim();
                if (!supervisor.isEmpty()) {
                    supervisorSet.add(supervisor);
                }
            }
        }
        cmbSupervisor.removeAllItems();
        for (String name : supervisorSet) {
            cmbSupervisor.addItem(name);
        }
    }

    // User input validation method
    private boolean validateFields() {
        // Supervisor validation
        Object selectedSupervisor = cmbSupervisor.getSelectedItem();
        if (selectedSupervisor == null || selectedSupervisor.toString().trim().isEmpty()) {
            showError("Please select a supervisor or choose 'N/A'.");
            return false;
        }

        // Last Name
        String lastName = txtLastName.getText().trim();
        if (!ValidationUtils.isNotEmpty(lastName)) {
            showError("Last Name cannot be empty.");
            return false;
        }
        if (!ValidationUtils.isValidName(lastName)) {
            showError("Last name should only contain letters, spaces, or Roman numerals.");
            return false;
        }

        // First Name
        String firstName = txtFirstName.getText().trim();
        if (!ValidationUtils.isNotEmpty(firstName)) {
            showError("First Name cannot be empty.");
            return false;
        }
        if (!ValidationUtils.isValidName(firstName)) {
            showError("First name should only contain letters, spaces, or Roman numerals.");
            return false;
        }

        // Birthday
        String birthday = txtBirthday.getText().trim();
        if (!ValidationUtils.isNotEmpty(birthday)) {
            showError("Birthday cannot be empty.");
            return false;
        }
        if (!ValidationUtils.isValidDate(birthday)) {
            showError("Birthday should be in the format MM/DD/YYYY.");
            return false;
        }

        // Address
        String address = txtAddress.getText().trim();
        if (!ValidationUtils.isNotEmpty(address)) {
            showError("Address cannot be empty.");
            return false;
        }

        // Phone Number
        String phone = txtPhoneNumber.getText().trim();
        if (!ValidationUtils.isNotEmpty(phone)) {
            showError("Phone number cannot be empty.");
            return false;
        }
        if (!ValidationUtils.isValidPhoneNumber(phone)) {
            showError("Phone number should be in the format 000-000-000.");
            return false;
        }

        // SSS
        String sss = txtSss.getText().trim();
        if (!ValidationUtils.isNotEmpty(sss)) {
            showError("SSS number cannot be empty.");
            return false;
        }
        if (!ValidationUtils.isValidSSS(sss)) {
            showError("SSS should be in the format 00-0000000-0.");
            return false;
        }

        // PhilHealth
        String philhealth = txtPhilHealthNumber.getText().trim();
        if (!ValidationUtils.isNotEmpty(philhealth)) {
            showError("PhilHealth number cannot be empty.");
            return false;
        }
        if (!ValidationUtils.isValidPhilHealth(philhealth)) {
            showError("PhilHealth number should be 12 digits.");
            return false;
        }

        // TIN
        String tin = txtTIN.getText().trim();
        if (!ValidationUtils.isNotEmpty(tin)) {
            showError("TIN cannot be empty.");
            return false;
        }
        if (!ValidationUtils.isValidTIN(tin)) {
            showError("TIN should be in the format 000-000-000-000.");
            return false;
        }

        // Pag-IBIG
        String pagibig = txtPagIBIG.getText().trim();
        if (!ValidationUtils.isNotEmpty(pagibig)) {
            showError("Pag-IBIG number cannot be empty.");
            return false;
        }
        if (!ValidationUtils.isValidPagIBIG(pagibig)) {
            showError("Pag-IBIG number should be 12 digits.");
            return false;
        }

        // Basic Salary
        String basicSalary = txtBasicSalary.getText().trim();
        if (!ValidationUtils.isNotEmpty(basicSalary)) {
            showError("Basic Salary cannot be empty.");
            return false;
        }
        if (!ValidationUtils.isValidNumeric(basicSalary)) {
            showError("Basic Salary should be numeric.");
            return false;
        }

        // Rice Subsidy
        String riceSubsidy = txtRiceSubsidy.getText().trim();
        if (!ValidationUtils.isNotEmpty(riceSubsidy)) {
            showError("Rice subsidy cannot be empty.");
            return false;
        }
        if (!ValidationUtils.isValidNumeric(riceSubsidy)) {
            showError("Rice Subsidy should be numeric.");
            return false;
        }

        // Phone Allowance
        String phoneAllowance = txtPhoneAllowance.getText().trim();
        if (!ValidationUtils.isNotEmpty(phoneAllowance)) {
            showError("Phone Allowance cannot be empty.");
            return false;
        }
        if (!ValidationUtils.isValidNumeric(phoneAllowance)) {
            showError("Phone Allowance should be numeric.");
            return false;
        }

        // Clothing Allowance
        String clothingAllowance = txtClothingAllowance.getText().trim();
        if (!ValidationUtils.isNotEmpty(clothingAllowance)) {
            showError("Clothing Allowance cannot be empty.");
            return false;
        }
        if (!ValidationUtils.isValidNumeric(clothingAllowance)) {
            showError("Clothing Allowance should be numeric.");
            return false;
        }

        // Semi-Gross
        String semiGross = txtSemiGross.getText().trim();
        if (!ValidationUtils.isNotEmpty(semiGross)) {
            showError("Semi-Gross cannot be empty.");
            return false;
        }
        if (!ValidationUtils.isValidNumeric(semiGross)) {
            showError("Gross Semi-Monthly should be numeric.");
            return false;
        }

        // Hourly Rate
        String hourlyRate = txtHourlyRate.getText().trim();
        if (!ValidationUtils.isNotEmpty(hourlyRate)) {
            showError("Hourly Rate cannot be empty.");
            return false;
        }
        if (!ValidationUtils.isValidNumeric(hourlyRate)) {
            showError("Hourly Rate should be numeric.");
            return false;
        }

        return true;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(NewEmployee.this, message);
    }

    private int getNextEmployeeID(DefaultTableModel model) {
        int maxID = 0;
        List<String[]> allRows = CSVUtils.readCSV("src/EmployeeDetails.csv");

        for (String[] row : allRows) {
            try {
                int id = Integer.parseInt(row[0].trim());
                maxID = Math.max(maxID, id);
            } catch (NumberFormatException ignored) {}
        }

        return maxID + 1;
    }
    private void appendRowToCSV(Object[] rowData) throws IOException {
        CSVUtils.appendRow("src/EmployeeDetails.csv",rowData);
    }
}