package gui.panels;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class DeductionPanel extends JPanel {

    public JLabel sssLabel;
    public JLabel pagibigLabel;
    public JLabel philHealthLabel;
    public JLabel birLabel;
    public JLabel lateDeductionLabel;
    public JLabel totalDeductionsLabel;

    private final Color white = Color.WHITE;
    private final Color tomatoJam = new Color(203, 52, 55);
    private final Color coralGlow = new Color(249, 133, 90);
    private final Color darkText = new Color(65, 55, 45);

    public DeductionPanel() {

        setLayout(new GridLayout(0, 2, 15, 13));
        setBackground(white);

        TitledBorder border = BorderFactory.createTitledBorder(
                new LineBorder(coralGlow, 2, true),
                "SALARY DEDUCTIONS");

        border.setTitleFont(new Font("Arial", Font.BOLD, 19));
        border.setTitleColor(tomatoJam);

        setBorder(BorderFactory.createCompoundBorder(
                border,
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        sssLabel = createResultLabel();
        pagibigLabel = createResultLabel();
        philHealthLabel = createResultLabel();
        birLabel = createResultLabel();
        lateDeductionLabel = createResultLabel();
        totalDeductionsLabel = createResultLabel();

        addResult("SSS (5%):", sssLabel);
        addResult("PAG-IBIG (2%):", pagibigLabel);
        addResult("PhilHealth (5%):", philHealthLabel);
        addResult("BIR:", birLabel);
        addResult("Late Deduction:", lateDeductionLabel);
        addResult("Total Deductions:", totalDeductionsLabel);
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

        sssLabel.setText("PHP 0.00");
        pagibigLabel.setText("PHP 0.00");
        philHealthLabel.setText("PHP 0.00");
        birLabel.setText("PHP 0.00");
        lateDeductionLabel.setText("PHP 0.00");
        totalDeductionsLabel.setText("PHP 0.00");
    }
}