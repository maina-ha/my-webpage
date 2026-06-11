import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class SimpleEventDemo extends JFrame {
    private JButton button;

    public SimpleEventDemo() {
        setTitle("Simple Event Handling");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Event Source: JButton
        button = new JButton("Click Me");

        // Event Listener: ActionListener
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Event Handling: response to click
                JOptionPane.showMessageDialog(null, "Button was clicked!");
            }
        });

        add(button); // Add source to JFrame
        setVisible(true); // Show window
    }

    public static void main(String[] args) {
        new SimpleEventDemo(); // Create and show frame
    }
}
