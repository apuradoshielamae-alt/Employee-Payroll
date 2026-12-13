package gui.panels;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.text.*;
import java.awt.*;

public class EmployeeInfoPanel extends JPanel {

    public JTextField firstNameField;
    public JTextField secondNameField;
    public JTextField middleNameField;
    public JTextField surnameField;
    public JTextField suffixField;

    public JTextField hoursField;
    public JTextField daysField;
    public JTextField rateField;

    public JComboBox<String> weekdaysBox;

    private final Color white = Color.WHITE;
    private final Color skyBlue = new Color(97, 196, 219);
    private final Color tomatoJam = new Color(203, 52, 55);
    private final Color darkText = new Color(65, 55, 45);

    public EmployeeInfoPanel() {

        setLayout(new GridLayout(0, 4, 15, 18));
        setBackground(white);
        setBorder(createPanelBorder("EMPLOYEE INFORMATION"));

        firstNameField = createField();
        secondNameField = createField();
        middleNameField = createField();
        surnameField = createField();
        suffixField = createField();

        hoursField = createField();
        daysField = createField();
        rateField = createField();

        weekdaysBox = new JComboBox<>(new String[]{
                "Yes - Weekdays Only",
                "No - Includes Weekends"
        });

        styleCombo(weekdaysBox);

        addFormItem("First Name:", firstNameField);
        addFormItem("Second Name:", secondNameField);
        addFormItem("Middle Name:", middleNameField);
        addFormItem("Surname:", surnameField);
        addFormItem("Suffix (Optional):", suffixField);

        addFormItem("Hours Worked Daily:", hoursField);
        addFormItem("Days per Cutoff:", daysField);
        addFormItem("Hourly Rate (PHP):", rateField);
        addFormItem("Weekdays Only?", weekdaysBox);

        setNumberOnly(hoursField);
        setNumberOnly(daysField);
        setNumberOnly(rateField);
    }

    private JTextField createField() {

        JTextField field = new JTextField();

        field.setFont(new Font("Arial", Font.PLAIN, 17));
        field.setBackground(white);
        field.setForeground(darkText);

        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(skyBlue, 1),
                BorderFactory.createEmptyBorder(9, 10, 9, 10)));

        return field;
    }

    private void styleCombo(JComboBox<String> combo) {

        combo.setFont(new Font("Arial", Font.PLAIN, 16));
        combo.setBackground(white);
        combo.setForeground(darkText);
    }

    private void addFormItem(String text, JComponent field) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 17));
        label.setForeground(darkText);

        add(label);
        add(field);
    }

    private TitledBorder createPanelBorder(String title) {

        TitledBorder border = BorderFactory.createTitledBorder(
                new LineBorder(new Color(249, 133, 90), 2, true),
                title);

        border.setTitleFont(new Font("Arial", Font.BOLD, 19));
        border.setTitleColor(tomatoJam);

        return border;
    }

    private void setNumberOnly(JTextField field) {

        AbstractDocument document =
                (AbstractDocument) field.getDocument();

        document.setDocumentFilter(new DocumentFilter() {

            private boolean isValid(String text) {
                return text.matches("\\d*(\\.\\d*)?");
            }

            @Override
            public void insertString(
                    FilterBypass fb,
                    int offset,
                    String string,
                    AttributeSet attr) throws BadLocationException {

                replace(fb, offset, 0, string, attr);
            }

            @Override
            public void replace(
                    FilterBypass fb,
                    int offset,
                    int length,
                    String text,
                    AttributeSet attrs) throws BadLocationException {

                if (text == null) {
                    text = "";
                }

                String current = fb.getDocument().getText(
                        0, fb.getDocument().getLength());

                String updated = current.substring(0, offset)
                        + text
                        + current.substring(offset + length);

                if (isValid(updated)) {
                    fb.replace(offset, length, text, attrs);
                }
            }
        });
    }
}