package gui.panels;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class SalarySummaryPanel extends JPanel {

    public JLabel regularHoursLabel;
    public JLabel overtimePayLabel;
    public JLabel totalHoursLabel;
    public JLabel grossSalaryLabel;

    private final Color white = Color.WHITE;
    private final Color tomatoJam = new Color(203, 52, 55);
    private final Color coralGlow = new Color(249, 133, 90);
    private final Color darkText = new Color(65, 55, 45);

    public SalarySummaryPanel() {

        setLayout(new GridLayout(0, 2, 15, 13));
        setBackground(white);

        TitledBorder border = BorderFactory.createTitledBorder(
                new LineBorder(coralGlow, 2, true),
                "PAYROLL SUMMARY");

        border.setTitleFont(new Font("Arial", Font.BOLD, 19));
        border.setTitleColor(tomatoJam);

        setBorder(BorderFactory.createCompoundBorder(
                border,
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        regularHoursLabel = createResultLabel();
        overtimePayLabel = createResultLabel();
        totalHoursLabel = createResultLabel();
        grossSalaryLabel = createResultLabel();

        addResult("Regular Hours:", regularHoursLabel);
        addResult("Overtime Pay:", overtimePayLabel);
        addResult("Hours per Cutoff:", totalHoursLabel);
        addResult("Gross Salary:", grossSalaryLabel);
    }

    private JLabel createResultLabel() {

        JLabel label = new JLabel("PHP 0.00");

        label.setFont(new Font("Arial", Font.BOLD, 17));
        label.setForeground(darkText);
        label.setHorizontalAlignment(SwingConstants.RIGHT);

        return label;
    }

    private void addResult(String text, JLabel result) {

        JLabel label = new JLabel(text);

        label.setFont(new Font("Arial", Font.PLAIN, 17));
        label.setForeground(darkText);

        add(label);
        add(result);
    }

    public void resetResults() {

        regularHoursLabel.setText("0.00 hours");
        overtimePayLabel.setText("PHP 0.00");
        totalHoursLabel.setText("0.00 hours");
        grossSalaryLabel.setText("PHP 0.00");
    }
}