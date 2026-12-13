
package gui;

import javax.swing.*;
import java.awt.*;

import gui.panels.*;

import calculation.SalaryComputation;
import calculation.LateDeduction;
import calculation.GovernmentDeductions;
import calculation.BIRDeduction;
import calculation.TotalDeductions;
import calculation.NetPay;

public class PayrollGUI extends JFrame {

    private final Color honeydew = new Color(246, 255, 234);
    private final Color softPeach = new Color(254, 222, 151);
    private final Color coralGlow = new Color(249, 133, 90);
    private final Color tomatoJam = new Color(203, 52, 55);
    private final Color skyBlue = new Color(97, 196, 219);
    private final Color darkText = new Color(65, 55, 45);
    private final Color white = Color.WHITE;

    private EmployeeInfoPanel employeePanel;
    private AdditionalWorkPanel additionalPanel;
    private SalarySummaryPanel summaryPanel;
    private DeductionPanel deductionPanel;
    private NetPayPanel netPanel;

    public PayrollGUI() {

        setTitle("Employee Payroll System");
        setSize(1150, 950);
        setMinimumSize(new Dimension(850, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(honeydew);

        // HEADER

        JPanel header = new JPanel();

        header.setLayout(
                new BoxLayout(header, BoxLayout.Y_AXIS));

        header.setBackground(tomatoJam);

        header.setBorder(
                BorderFactory.createEmptyBorder(22, 28, 22, 28));

        JLabel title = new JLabel("EMPLOYEE PAYROLL SYSTEM");

        title.setFont(new Font("Serif", Font.BOLD, 38));
        title.setForeground(honeydew);

        JLabel subtitle = new JLabel("PAYROLL MANAGEMENT");

        subtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        subtitle.setForeground(softPeach);

        header.add(title);
        header.add(Box.createVerticalStrut(7));
        header.add(subtitle);

        mainPanel.add(header, BorderLayout.NORTH);

        // MAIN CONTENT

        JPanel content = new JPanel();

        content.setLayout(
                new BoxLayout(content, BoxLayout.Y_AXIS));

        content.setBackground(honeydew);

        content.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // CREATE PANEL OBJECTS

        employeePanel = new EmployeeInfoPanel();
        additionalPanel = new AdditionalWorkPanel();
        summaryPanel = new SalarySummaryPanel();
        deductionPanel = new DeductionPanel();
        netPanel = new NetPayPanel();

        // PANEL SIZES

        setPanelSize(employeePanel, 300);
        setPanelSize(additionalPanel, 200);
        setPanelSize(summaryPanel, 220);
        setPanelSize(deductionPanel, 330);
        setPanelSize(netPanel, 90);

        // ADD PANELS TO CONTENT

        content.add(employeePanel);
        content.add(Box.createVerticalStrut(18));

        content.add(additionalPanel);
        content.add(Box.createVerticalStrut(18));

        content.add(summaryPanel);
        content.add(Box.createVerticalStrut(18));

        content.add(deductionPanel);
        content.add(Box.createVerticalStrut(18));

        content.add(netPanel);

        // SCROLL PANE

        JScrollPane scrollPane = new JScrollPane(content);

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        scrollPane.getVerticalScrollBar().setUnitIncrement(20);
        scrollPane.setBorder(null);

        scrollPane.getViewport().setBackground(honeydew);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // BUTTONS

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 15, 15));

        buttonPanel.setBackground(honeydew);

        JButton calculateButton =
                createButton("CALCULATE", tomatoJam, white);

        JButton clearButton =
                createButton("CLEAR", coralGlow, darkText);

        JButton exitButton =
                createButton("EXIT", skyBlue, darkText);

        buttonPanel.add(calculateButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);

        calculateButton.addActionListener(
                e -> calculatePayroll());

        clearButton.addActionListener(
                e -> clearFields());

        exitButton.addActionListener(
                e -> System.exit(0));

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
        setVisible(true);
    }

    private void setPanelSize(JPanel panel, int height) {

        panel.setPreferredSize(new Dimension(1000, height));

        panel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, height));

        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private JButton createButton(
            String text,
            Color background,
            Color foreground) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 17));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);

        button.setBorder(
                BorderFactory.createEmptyBorder(15, 28, 15, 28));

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // =====================================
    // CALCULATE PAYROLL
    // =====================================

    private void calculatePayroll() {

        try {

            // EMPLOYEE NAME

            String firstName =
                    employeePanel.firstNameField.getText().trim();

            String secondName =
                    employeePanel.secondNameField.getText().trim();

            String middleName =
                    employeePanel.middleNameField.getText().trim();

            String surname =
                    employeePanel.surnameField.getText().trim();

            String suffix =
                    employeePanel.suffixField.getText().trim();

            if (firstName.isEmpty() || surname.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter First Name and Surname.");

                return;
            }

            String employeeName =
                    firstName
                            + (secondName.isEmpty() ? "" : " " + secondName)
                            + (middleName.isEmpty() ? "" : " " + middleName)
                            + " " + surname
                            + (suffix.isEmpty() ? "" : " " + suffix);

            // NUMERIC INPUTS

            double hoursWorkedDaily =
                    Double.parseDouble(
                            employeePanel.hoursField.getText());

            double daysPerCutoff =
                    Double.parseDouble(
                            employeePanel.daysField.getText());

            double hourlyRate =
                    Double.parseDouble(
                            employeePanel.rateField.getText());

            double overtimeHours = 0;
            double lateTimes = 0;
            double absentDays = 0;

            // OVERTIME

            if (additionalPanel.overtimeBox.getSelectedItem()
                    .equals("Yes")) {

                overtimeHours =
                        Double.parseDouble(
                                additionalPanel.overtimeHoursField.getText());
            }

            // LATE

            if (additionalPanel.lateBox.getSelectedItem()
                    .equals("Yes")) {

                lateTimes =
                        Double.parseDouble(
                                additionalPanel.lateField.getText());
            }

            // ABSENT

            if (additionalPanel.absentBox.getSelectedItem()
                    .equals("Yes")) {

                absentDays =
                        Double.parseDouble(
                                additionalPanel.absentField.getText());
            }

            // VALIDATION

            if (hoursWorkedDaily <= 0 ||
                    daysPerCutoff <= 0 ||
                    hourlyRate <= 0 ||
                    overtimeHours < 0 ||
                    lateTimes < 0 ||
                    absentDays < 0 ||
                    absentDays > daysPerCutoff) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter valid positive values.");

                return;
            }

            // SALARY COMPUTATION

            double attendedDays =
                    SalaryComputation.calculateAttendedDays(
                            daysPerCutoff, absentDays);

            double regularHours =
                    SalaryComputation.calculateRegularHours(
                            hoursWorkedDaily, attendedDays);

            double overtimePay =
                    SalaryComputation.calculateOvertimePay(
                            overtimeHours, hourlyRate);

            double totalHours =
                    SalaryComputation.calculateTotalHours(
                            regularHours, overtimeHours);

            double grossSalary =
                    SalaryComputation.calculateGrossSalary(
                            totalHours, hourlyRate);

            // SALARY DEDUCTIONS

            double lateDeduction =
                    LateDeduction.calculate(lateTimes, hourlyRate);

            double sss =
                    GovernmentDeductions.calculateSSS(grossSalary);

            double pagibig =
                    GovernmentDeductions.calculatePagibig(grossSalary);

            double philHealth =
                    GovernmentDeductions.calculatePhilHealth(grossSalary);

            double bir =
                    BIRDeduction.calculate(grossSalary);

            double totalDeductions =
                    TotalDeductions.calculate(
                            sss,
                            pagibig,
                            philHealth,
                            bir,
                            lateDeduction);

            // NET PAY

            double netPay =
                    NetPay.calculate(grossSalary, totalDeductions);

            // DISPLAY SALARY COMPUTATION

            summaryPanel.regularHoursLabel.setText(
                    String.format("%.2f hours", regularHours));

            summaryPanel.overtimePayLabel.setText(
                    String.format("PHP %.2f", overtimePay));

            summaryPanel.totalHoursLabel.setText(
                    String.format("%.2f hours", totalHours));

            summaryPanel.grossSalaryLabel.setText(
                    String.format("PHP %.2f", grossSalary));

            // DISPLAY DEDUCTIONS

            deductionPanel.sssLabel.setText(
                    String.format("PHP %.2f", sss));

            deductionPanel.pagibigLabel.setText(
                    String.format("PHP %.2f", pagibig));

            deductionPanel.philHealthLabel.setText(
                    String.format("PHP %.2f", philHealth));

            deductionPanel.birLabel.setText(
                    String.format("PHP %.2f", bir));

            deductionPanel.lateDeductionLabel.setText(
                    String.format("PHP %.2f", lateDeduction));

            deductionPanel.totalDeductionsLabel.setText(
                    String.format("PHP %.2f", totalDeductions));

            // DISPLAY NET PAY

            netPanel.netPayLabel.setText(
                    String.format("PHP %.2f", netPay));

            JOptionPane.showMessageDialog(
                    this,
                    "Payroll successfully calculated for "
                            + employeeName + "!");

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numbers in all required fields.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // =====================================
    // CLEAR FIELDS
    // =====================================

    private void clearFields() {

        // EMPLOYEE INFORMATION

        employeePanel.firstNameField.setText("");
        employeePanel.secondNameField.setText("");
        employeePanel.middleNameField.setText("");
        employeePanel.surnameField.setText("");
        employeePanel.suffixField.setText("");

        employeePanel.hoursField.setText("");
        employeePanel.daysField.setText("");
        employeePanel.rateField.setText("");

        employeePanel.weekdaysBox.setSelectedIndex(0);

        // ADDITIONAL WORK DETAILS

        additionalPanel.resetFields();

        // RESET RESULTS

        summaryPanel.resetResults();
        deductionPanel.resetResults();
        netPanel.resetResult();
    }

    // =====================================
    // MAIN METHOD
    // =====================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new PayrollGUI();
        });
    }
}
