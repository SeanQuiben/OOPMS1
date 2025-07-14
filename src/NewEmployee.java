import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.regex.Pattern;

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
    private JTextField txtSupervisor;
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
                            txtSupervisor.getText().trim(),
                            txtBasicSalary.getText().trim(),
                            txtRiceSubsidy.getText().trim(),
                            txtPhoneAllowance.getText().trim(),
                            txtClothingAllowance.getText().trim(),
                            txtSemiGross.getText().trim(),
                            txtHourlyRate.getText().trim()
                    };

                    appendRowToCSV(newRow);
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

    private boolean validateFields() {
        if (!isValidName(txtFirstName.getText().trim())) {
            showError("First name contains invalid characters."); return false;
        }
        if (!isValidName(txtLastName.getText().trim())) {
            showError("Last name contains invalid characters."); return false;
        }
        if (!Pattern.matches("\\d{2}/\\d{2}/\\d{4}", txtBirthday.getText().trim())) {
            showError("Birthday must be in MM/DD/YYYY format."); return false;
        }
        if (!Pattern.matches("[\\d-]+", txtPhoneNumber.getText().trim())) {
            showError("Phone number must contain digits and hyphens only.");
            return false;
        }
        if (!Pattern.matches("\\d{2}-\\d{7}-\\d", txtSss.getText().trim())) {
            showError("SSS number must be in the sample format: xx-xxxxxxx-x"); return false;
        }
        if (!Pattern.matches("\\d{12}", txtPhilHealthNumber.getText().trim())) {
            showError("Philhealth number must be 12 digits long."); return false;
        }
        if (!Pattern.matches("\\d{3}-\\d{3}-\\d{3}-\\d{3}", txtTIN.getText().trim())) {
            showError("TIN number must be in the  sample format: xxx-xxx-xxx-xxx"); return false;
        }
        if (!Pattern.matches("\\d{12}", txtPagIBIG.getText().trim())) {
            showError("Pag-ibig number must be 12 digits long."); return false;
        }
        if (!isValidName(txtSupervisor.getText().trim())) {
            showError("Supervisor name contains invalid characters."); return false;
        }
        if (!isNumeric(txtBasicSalary.getText().trim(), "Basic Salary")) return false;
        if (!isNumeric(txtRiceSubsidy.getText().trim(), "Rice Subsidy")) return false;
        if (!isNumeric(txtPhoneAllowance.getText().trim(), "Phone Allowance")) return false;
        if (!isNumeric(txtClothingAllowance.getText().trim(), "Clothing Allowance")) return false;
        if (!isNumeric(txtSemiGross.getText().trim(), "Gross Semi-monthly Rate")) return false;
        if (!isNumeric(txtHourlyRate.getText().trim(), "Hourly Rate")) return false;

        return true;
    }

    private boolean isValidName(String name) {
        return Pattern.matches("^[A-Za-z\\s\\-']+(\\sI{1,3}|\\sIV|\\sV)?$", name);
    }

    private boolean isNumeric(String text, String fieldName) {
        try {
            Double.parseDouble(text);
            return true;
        } catch (NumberFormatException e) {
            showError("Please enter a valid numeric value for: " + fieldName);
            return false;
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(NewEmployee.this, message);
    }

    private int getNextEmployeeID(DefaultTableModel model) {
        int maxID = 0;
        try {
            MotorPHCSVLoader tempLoader = new MotorPHCSVLoader("src/Data.csv");
            for (Employee emp : tempLoader.getAllEmployees()) {
                maxID = Math.max(maxID, emp.getEmployeeNumber());
            }
        } catch (Exception e) {
            for (int i = 0; i < model.getRowCount(); i++) {
                Object value = model.getValueAt(i, 0);
                if (value instanceof Integer) {
                    maxID = Math.max(maxID, (Integer) value);
                } else {
                    try {
                        int id = Integer.parseInt(value.toString());
                        maxID = Math.max(maxID, id);
                    } catch (NumberFormatException ex) {
                        // Skip
                    }
                }
            }
        }
        return maxID + 1;
    }

    private void appendRowToCSV(Object[] rowData) throws IOException {
        String filePath = "src/Data.csv";

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath, true))) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < rowData.length; i++) {
                Object value = rowData[i];
                String cell = value == null ? "" : value.toString();
                if (cell.contains(",") || cell.contains("\"")) {
                    cell = "\"" + cell.replace("\"", "\"\"") + "\"";
                }
                sb.append(cell);
                if (i < rowData.length - 1) sb.append(",");
            }
            bw.write(sb.toString());
            bw.newLine();
        }
    }
}