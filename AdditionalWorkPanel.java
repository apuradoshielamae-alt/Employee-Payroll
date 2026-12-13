package gui.panels;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.text.*;
import java.awt.*;

public class AdditionalWorkPanel extends JPanel {

    public JComboBox<String> overtimeBox;
    public JComboBox<String> lateBox;
    public JComboBox<String> absentBox;

    public JTextField overtimeHoursField;
    public JTextField lateField;
    public JTextField absentField;

    private final Color white = Color.WHITE;
    private final Color honeydew = new Color(246, 255, 234);
    private final Color skyBlue = new Color(97, 196, 219);
    private final Color tomatoJam = new Color(203, 52, 55);
    private final Color darkText = new Color(65, 55, 45);

    public AdditionalWorkPanel() {

        setLayout(new GridLayout(3, 4, 15, 18));
        setBackground(white);
        setBorder(createPanelBorder("ADDITIONAL WORK DETAILS"));

        overtimeBox = createCombo("No", "Yes");
        lateBox = createCombo("No", "Yes");
        absentBox = createCombo("No", "Yes");

        overtimeHoursField = createField("0");
        lateField = createField("0");
        absentField = createField("0");

        setNumberOnly(overtimeHoursField);
        setNumberOnly(lateField);
        setNumberOnly(absentField);

        addFormItem("Worked Overtime?", overtimeBox);
        addFormItem("Overtime Hours:", overtimeHoursField);

        addFormItem("Has Been Late?", lateBox);
        addFormItem("Times Late:", lateField);

        addFormItem("Has Been Absent?", absentBox);
        addFormItem("Days Absent:", absentField);

        setConditionalField(overtimeBox, overtimeHoursField);
        setConditionalField(lateBox, lateField);
        setConditionalField(absentBox, absentField);

        overtimeBox.addActionListener(e ->
                updateConditionalField(overtimeBox, overtimeHoursField));

        lateBox.addActionListener(e ->
                updateConditionalField(lateBox, lateField));

        absentBox.addActionListener(e ->
                updateConditionalField(absentBox, absentField));
    }

    private JTextField createField(String value) {

        JTextField field = new JTextField(value);

        field.setFont(new Font("Arial", Font.PLAIN, 17));
        field.setBackground(white);
        field.setForeground(darkText);

        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(skyBlue, 1),
                BorderFactory.createEmptyBorder(9, 10, 9, 10)));

        return field;
    }

    private JComboBox<String> createCombo(String... options) {

        JComboBox<String> combo = new JComboBox<>(options);

        combo.setFont(new Font("Arial", Font.PLAIN, 16));
        combo.setBackground(white);
        combo.setForeground(darkText);

        return combo;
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

    private void setConditionalField(
            JComboBox<String> combo,
            JTextField field) {

        boolean isYes = combo.getSelectedItem().equals("Yes");

        field.setEditable(isYes);
        field.setFocusable(isYes);
        field.setEnabled(isYes);

        field.setBackground(isYes ? white : honeydew);

        if (!isYes) {
            field.setText("0");
        }
    }

    private void updateConditionalField(
            JComboBox<String> combo,
            JTextField field) {

        setConditionalField(combo, field);
    }

    public void resetFields() {

        overtimeBox.setSelectedIndex(0);
        lateBox.setSelectedIndex(0);
        absentBox.setSelectedIndex(0);

        setConditionalField(overtimeBox, overtimeHoursField);
        setConditionalField(lateBox, lateField);
        setConditionalField(absentBox, absentField);
    }
}