import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JTextArea;

public class OrderSystem extends JFrame {   // <-- changed here
    private JComboBox<String> qtyTea, qtyPizza, qtyBurger;
    private JTextArea totalAmountArea;
    private JTextArea resultArea;

    private final int priceTea = 50;
    private final int pricePizza = 200;
    private final int priceBurger = 120;

    public OrderSystem() {   // <-- constructor updated
        setTitle("Order System");
        setSize(500, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(8, 2));

        getContentPane().setBackground(Color.BLUE);

        Font customFont = new Font("Arial", Font.PLAIN, 14);

        JLabel teaLabel = new JLabel("Tea (50 each):");
        teaLabel.setFont(customFont);
        add(teaLabel);

        qtyTea = new JComboBox<>();
        for (int i = 0; i <= 10; i++) qtyTea.addItem("Tea x " + i);
        qtyTea.setFont(customFont);
        add(qtyTea);

        JLabel pizzaLabel = new JLabel("Pizza (200 each):");
        pizzaLabel.setFont(customFont);
        add(pizzaLabel);

        qtyPizza = new JComboBox<>();
        for (int i = 0; i <= 10; i++) qtyPizza.addItem("Pizza x " + i);
        qtyPizza.setFont(customFont);
        add(qtyPizza);

        JLabel burgerLabel = new JLabel("Burger (120 each):");
        burgerLabel.setFont(customFont);
        add(burgerLabel);

        qtyBurger = new JComboBox<>();
        for (int i = 0; i <= 10; i++) qtyBurger.addItem("Burger x " + i);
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
        orderBtn.setBackground