package gui.panels;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class NetPayPanel extends JPanel {

    public JLabel netPayLabel;

    private final Color skyBlue = new Color(97, 196, 219);
    private final Color tomatoJam = new Color(203, 52, 55);
    private final Color darkText = new Color(65, 55, 45);

    public NetPayPanel() {

        setLayout(new BorderLayout());
        setBackground(skyBlue);

        setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(tomatoJam, 2, true),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)));

        JLabel netTitle = new JLabel("NET PAY");

        netTitle.setFont(new Font("Arial", Font.BOLD, 30));
        netTitle.setForeground(darkText);

        netPayLabel = new JLabel("PHP 0.00");

        netPayLabel.setFont(new Font("Arial", Font.BOLD, 30));
        netPayLabel.setForeground(darkText);

        add(netTitle, BorderLayout.WEST);
        add(netPayLabel, BorderLayout.EAST);
    }

    public void resetResult() {
        netPayLabel.setText("PHP 0.00");
    }
}