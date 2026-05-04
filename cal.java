import javax.swing.*;
import java.awt.event.*;

public class SimpleCalculator {

    public static void main(String[] args) {

        // Frame (Window)
        JFrame frame = new JFrame("Simple Calculator");

        // Input fields
        JTextField num1 = new JTextField();
        num1.setBounds(50, 50, 150, 30);

        JTextField num2 = new JTextField();
        num2.setBounds(50, 100, 150, 30);

        // Button
        JButton addBtn = new JButton("Add");
        addBtn.setBounds(50, 150, 80, 30);

        // Result label
        JLabel result = new JLabel("Result: ");
        result.setBounds(50, 200, 200, 30);

        // Button action (logic)
        addBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int a = Integer.parseInt(num1.getText());
                int b = Integer.parseInt(num2.getText());

                int sum = a + b;

                result.setText("Result: " + sum);
            }
        });

        // Add components to frame
        frame.add(num1);
        frame.add(num2);
        frame.add(addBtn);
        frame.add(result);

        // Frame settings
        frame.setSize(300, 300);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}