import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class FoodSystem extends JFrame {
    private JComboBox<Integer> qtyTea, qtyPizza, qtyBurger;
    private JTextArea totalAmountArea;
    private JTextArea resultArea;

    private final int priceTea = 50;
    private final int pricePizza = 200;
    private final int priceBurger = 120;

    public FoodSystem() {
        setTitle("Food System");
        setSize(500, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(8, 2));

        getContentPane().setBackground(Color.BLUE);

        Font customFont = new Font("Arial", Font.PLAIN, 14);

        JLabel teaLabel = new JLabel("Tea (50 each):");
        teaLabel.setFont(customFont);
        add(teaLabel);

        qtyTea = new JComboBox<>();
        for (int i = 0; i <= 10; i++) qtyTea.addItem(i);
        qtyTea.setFont(customFont);
        add(qtyTea);

        JLabel pizzaLabel = new JLabel("Pizza (200 each):");
        pizzaLabel.setFont(customFont);
        add(pizzaLabel);

        qtyPizza = new JComboBox<>();
        for (int i = 0; i <= 10; i++) qtyPizza.addItem(i);
        qtyPizza.setFont(customFont);
        add(qtyPizza);

        JLabel burgerLabel = new JLabel("Burger (120 each):");
        burgerLabel.setFont(customFont);
        add(burgerLabel);

        qtyBurger = new JComboBox<>();
        for (int i = 0; i <= 10; i++) qtyBurger.addItem(i);
        qtyBurger.setFont(customFont);
        add(qtyBurger);

        JLabel amountLabel = new JLabel("Enter total amount:");
        amountLabel.setFont(customFont);
        add(amountLabel);

        totalAmountArea = new JTextArea(1, 10);
        totalAmountArea.setFont(customFont);
        add(totalAmountArea);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setFont(customFont);
        add(resultLabel);

        resultArea = new JTextArea(3, 20);
        resultArea.setEditable(false);
        resultArea.setFont(customFont);
        add(resultArea);

        JButton orderBtn = new JButton("Order");
        orderBtn.setFont(customFont);
        orderBtn.setBackground(Color.CYAN);
        orderBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                processOrder();
            }
        });
        add(orderBtn);
    }

    private void processOrder() {
        int qtyT = (int) qtyTea.getSelectedItem();
        int qtyP = (int) qtyPizza.getSelectedItem();
        int qtyB = (int) qtyBurger.getSelectedItem();

        int totalCost = (qtyT * priceTea) + (qtyP * pricePizza) + (qtyB * priceBurger);

        try {
            int enteredAmount = Integer.parseInt(totalAmountArea.getText().trim());

            if (enteredAmount < totalCost) {
                resultArea.setText("REJECT: Amount too low.\nRequired: " + totalCost);
            } else if (enteredAmount == totalCost) {
                resultArea.setText("Order Accepted. No change.\nTotal: " + totalCost);
            } else {
                int change = enteredAmount - totalCost;
                resultArea.setText("CHANGE: " + change + "\nTotal Cost: " + totalCost);
            }
        } catch (NumberFormatException ex) {
            resultArea.setText("Please enter a valid number for amount.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FoodSystem().setVisible(true);
        });
    }
}

