import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class NumberGuessingGameGUI extends JFrame {
    private JTextField guessField;
    private JButton guessButton;
    private JLabel instructionLabel;
    private int numberToGuess;
    private int attempts;

    public NumberGuessingGameGUI() {
        // Setup window
        setTitle("Number Guessing Game");
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Initialize game logic
        Random random = new Random();
        numberToGuess = random.nextInt(100) + 1;
        attempts = 0;

        // GUI components
        instructionLabel = new JLabel("Guess a number between 1 and 100:");
        guessField = new JTextField(10);
        guessButton = new JButton("Guess");

        // Add components to window
        add(instructionLabel);
        add(guessField);
        add(guessButton);

        // Button action
        guessButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int userGuess = Integer.parseInt(guessField.getText());
                    attempts++;

                    if (userGuess < numberToGuess) {
                        JOptionPane.showMessageDialog(null, "Too low! Try again.");
                    } else if (userGuess > numberToGuess) {
                        JOptionPane.showMessageDialog(null, "Too high! Try again.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Correct! You guessed it in " + attempts + " attempts.");
                        resetGame();
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid number.");
                }
            }
        });

        setVisible(true);
    }

    private void resetGame() {
        Random random = new Random();
        numberToGuess = random.nextInt(100) + 1;
        attempts = 0;
        guessField.setText("");
    }

    public static void main(String[] args) {
        new NumberGuessingGameGUI();
    }
}
