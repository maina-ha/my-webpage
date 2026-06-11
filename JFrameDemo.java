import javax.swing.*;

public class JFrameDemo {
    public static void main(String[] args) {
        // Create a JFrame object (main window)
        JFrame frame = new JFrame("My First JFrame");

        // Set the size of the window (width x height)
        frame.setSize(400, 300);

        // Define what happens when you close the window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Add a label inside the frame
        JLabel label = new JLabel("Hello, this is a JFrame!");
        frame.add(label);

        // Make the window visible
        frame.setVisible(true);
    }
}
