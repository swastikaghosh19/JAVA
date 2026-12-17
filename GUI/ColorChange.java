import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorChange {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Color Changer");
        frame.setSize(400, 300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        String[] colorNames = {"ORANGE", "PINK", "RED", "BLACK"};
        Color[] colors = {Color.ORANGE, Color.PINK, Color.RED, Color.BLACK};

        
        JList<String> colorList = new JList<>(colorNames);
        colorList.setBounds(30, 30, 120, 100);
        frame.add(colorList);

        
        JButton btn = new JButton("Change Color");
        btn.setBounds(30, 150, 150, 30);
        frame.add(btn);

        JPanel panel = new JPanel();
        panel.setBounds(200, 30, 150, 150);
        panel.setBackground(Color.WHITE);
        frame.add(panel);

        
        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int index = colorList.getSelectedIndex();

                if (index != -1) {
                    panel.setBackground(colors[index]);
                } else {
                    JOptionPane.showMessageDialog(frame, "Please select a color");
                }
            }
        });

        frame.setVisible(true);
    } 
}