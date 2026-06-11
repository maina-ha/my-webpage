import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class LaFamiliaPoster extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Background
        g.setColor(new Color(30, 30, 30)); // dark background
        g.fillRect(0, 0, getWidth(), getHeight());

        // Title
        g.setColor(Color.ORANGE);
        g.setFont(new Font("SansSerif", Font.BOLD, 40));
        g.drawString("LA FAMILIA HUNTERS FC", 50, 80);

        // Subtitle
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.ITALIC, 20));
        g.drawString("Karatina University Football Club", 50, 120);

        // Slogan
        g.setColor(Color.CYAN);
        g.setFont(new Font("Serif", Font.BOLD, 24));
        g.drawString("United in Spirit, Strong in Game!", 50, 160);

        // Decorative shapes
        g.setColor(Color.ORANGE);
        g.fillOval(400, 200, 150, 100);

        g.setColor(Color.GREEN);
        g.fillRect(50, 220, 200, 100);

        // Event Info
        g.setColor(Color.WHITE);
        g.setFont(new Font("Monospaced", Font.BOLD, 18));
        g.drawString("JOIN US FOR 2026 SEASON TRYOUTS!", 50, 350);
        g.drawString("DATE: MARCH 15, 2026", 50, 380);
        g.drawString("VENUE: HUNTERS FIELD", 50, 410);

        // Footer
        g.setColor(Color.LIGHT_GRAY);
        g.setFont(new Font("SansSerif", Font.BOLD, 16));
        g.drawString("Become part of our winning team!", 50, 460);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("La Familia Hunters FC Poster");
        LaFamiliaPoster poster = new LaFamiliaPoster();
        frame.add(poster);
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

