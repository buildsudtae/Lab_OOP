import java.awt.*;
import javax.swing.*;

public class TellerGUI {
    private JFrame b1;
    private JPanel p1,p2;
    private JLabel l1,l2;
    private JTextField t1,t2;
    private JButton c1,c2,c3;
    
    public TellerGUI(){
        b1 = new JFrame("Teller GUI");
        p1 = new JPanel();
        p2 = new JPanel();
        l1 = new JLabel("Balance");
        l2 = new JLabel("Amount");
        t1 = new JTextField("6000");
        t2 = new JTextField();
        c1 = new JButton("Deposite");
        c2 = new JButton("Withdraw");
        c3 = new JButton("Exit");
        
        p1.setLayout(new GridLayout(2,2));
        t1.setEditable(false);
        p1.add(l1);
        p1.add(t1);
        p1.add(l2);
        p1.add(t2);
        p2.add(c1);
        p2.add(c2);
        p2.add(c3);
        b1.add(p1,BorderLayout.NORTH);
        b1.add(p2);
        
        b1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        b1.pack();
        b1.setVisible(true);
    }
    public static void main(String[] args) {
        new TellerGUI();
    }
}
