import javax.swing.*;
import java.awt.event.*;

public class SimpleCalculator {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Calculator");
        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        String[] labelText = {
            "Enter First Number:",
            "Enter Second Number:",
            "Result:"
        };

        JLabel[] labels = new JLabel[labelText.length];
        JTextField[] fields = new JTextField[labelText.length];

        int y = 30;

        for (int i = 0; i < labelText.length; i++) {
            labels[i] = new JLabel(labelText[i]);
            labels[i].setBounds(30, y, 150, 25);
            frame.add(labels[i]);

            fields[i] = new JTextField();
            fields[i].setBounds(180, y, 150, 25);
            frame.add(fields[i]);

            y += 40;
        }

        // Buttons (No hardcoding)
        String[] btnNames = {"Add", "Sub", "Multiply", "Reset"};
        JButton[] buttons = new JButton[btnNames.length];

        int x = 30;
        for (int i = 0; i < btnNames.length; i++) {
            buttons[i] = new JButton(btnNames[i]);
            buttons[i].setBounds(x, y, 90, 30);
            frame.add(buttons[i]);
            x += 90;
        }

        
        buttons[0].addActionListener(e -> {
            double a = Double.parseDouble(fields[0].getText());
            double b = Double.parseDouble(fields[1].getText());
            fields[2].setText(String.valueOf(a + b));
        });

        buttons[1].addActionListener(e -> {
            double a = Double.parseDouble(fields[0].getText());
            double b = Double.parseDouble(fields[1].getText());
            fields[2].setText(String.valueOf(a - b));
        });

        buttons[2].addActionListener(e -> {
            double a = Double.parseDouble(fields[0].getText());
            double b = Double.parseDouble(fields[1].getText());
            fields[2].setText(String.valueOf(a * b));
        });

        buttons[3].addActionListener(e -> {
            for (JTextField f : fields) {
                f.setText("");
            }
        });

        frame.setVisible(true);
    }
}