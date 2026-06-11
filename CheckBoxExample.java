import javax.swing.*;
import java.awt.event.*;
public class CheckBoxExample extends JFrame implements ActionListener{
    JLabel l;
    JCheckBox cb1,cb2,cb3;
    JButton b;
    CheckBoxExample(){
        l=new JLabel("Food ordering system");
        l.setBounds(50,50,300,20);
        cb1=new JCheckBox("Pizza @100");
        cb1.setBounds(getBounds());
    
}
