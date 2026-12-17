import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegistrationFormDynamic {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Registration Form");
        frame.setSize(500, 600);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        ImageIcon icon = new ImageIcon("logo.png");
        JLabel imgLabel = new JLabel(icon);
        imgLabel.setBounds(180, 10, 100, 100);
        frame.add(imgLabel);

        
        String[] labels = {"Name:", "Address:", "Gender:", "Hobbies:"};
        int y = 130;

        for (int i = 0; i < labels.length; i++) {
            JLabel lbl = new JLabel(labels[i]);
            lbl.setBounds(50, y, 100, 25);
            frame.add(lbl);

            if (labels[i].equals("Name:")) {
                JTextField tf = new JTextField();
                tf.setBounds(150, y, 200, 25);
                frame.add(tf);

            } else if (labels[i].equals("Address:")) {
                JTextArea ta = new JTextArea();
                ta.setBounds(150, y, 200, 60);
                frame.add(ta);
                y += 40;

            } else if (labels[i].equals("Gender:")) {
                String[] genders = {"Male", "Female", "Other"};
                ButtonGroup bg = new ButtonGroup();

                int x = 150;
                for (int j = 0; j < genders.length; j++) {
                    JRadioButton rb = new JRadioButton(genders[j]);
                    rb.setBounds(x, y, 80, 25);
                    bg.add(rb);
                    frame.add(rb);
                    x += 80;
                }

            } else if (labels[i].equals("Hobbies:")) {
                String[] hobbies = {"Reading", "Sports", "Music", "Travel"};
                int x = 150;

                for (int j = 0; j < hobbies.length; j++) {
                    JCheckBox cb = new JCheckBox(hobbies[j]);
                    cb.setBounds(x, y, 100, 25);
                    frame.add(cb);
                    x += 100;

                    if (x > 300) {
                        x = 150;
                        y += 30;
                    }
                }
            }
            y += 40;
        }

        
        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(150, y, 100, 30);
        frame.add(submitBtn);

        frame.setVisible(true);
    }
}