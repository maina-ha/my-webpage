import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;

import org.w3c.dom.events.MouseEvent;

public class PopupMenuExample {

    
}PopupMenuExample {
    PopupMenuExample() {
        JFrame f = new JFrame("PopupMenu Example");
        JLabel label = new JLabel("Right-click anywhere", JLabel.CENTER);
        label.setBounds(50, 50, 300, 30);

        JPopupMenu popupmenu = new JPopupMenu("Edit");
        JMenuItem cut = new JMenuItem("Cut");
        JMenuItem copy = new JMenuItem("Copy");
        JMenuItem paste = new JMenuItem("Paste");

        popupmenu.add(cut);
        popupmenu.add(copy);
        popupmenu.add(paste);

        // Show popup menu on right-click
        f.addMouseListener(new MouseAdapter() {
            public void mouseReleased(MouseEvent e) {
                if (e.isPopupTrigger()) {
                    popupmenu.show(f, e.getX(), e.getY());
                }
            }
        });

        cut.addActionListener(e -> label.setText("Cut MenuItem clicked."));
        copy.addActionListener(e -> label.setText("Copy MenuItem clicked."));
        paste.addActionListener(e -> label.setText("Paste MenuItem clicked."));

        f.add(label);
        f.setSize(400, 400);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    public static void main(String[] args) {
        new PopupMenuExample();
    }
}


