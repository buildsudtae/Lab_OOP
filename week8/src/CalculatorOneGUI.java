import java.awt.*;
import javax.swing.*;

public class CalculatorOneGUI {
    private JFrame f;
    private JPanel p2;
    private JTextField tf1,tf2,tf3;
    private JButton b1,b2,b3,b4;
    
    public CalculatorOneGUI(){
        f = new JFrame();
        p2 = new JPanel();
        tf1 = new JTextField();
        tf2 = new JTextField();
        tf3 = new JTextField();
        b1 = new JButton("plus");
        b2 = new JButton("minus");
        b3 = new JButton("multiply");
        b4 = new JButton("divide");
        
        f.setLayout(new GridLayout(4,1));
        f.add(tf1);
        f.add(tf2);
        p2.add(b1);
        p2.add(b2);
        p2.add(b3);
        p2.add(b4);
        f.add(p2);
        f.add(tf3);
        
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setBounds(600, 300, 50, 50);
        f.setVisible(true);
    }
    public static void main(String[] args) {
        new CalculatorOneGUI();
    }
}
