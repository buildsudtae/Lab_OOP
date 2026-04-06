import java.awt.*;
import javax.swing.*;

public class BookAdd {
    private JFrame f1;
    private JPanel p1,p2;
    private JLabel l1,l2,l3;
    private JTextField tf1,tf2;
    private JComboBox box;
    private JButton b1;
    private bookAddhandler ba1;
    private Bookarr ba;
    
    public BookAdd(Bookarr ba){
        f1 = new JFrame();
        p1 = new JPanel();
        p2 = new JPanel();
        l1 = new JLabel("   Name");
        l2 = new JLabel("   Price");
        l3 = new JLabel("   Type");
        tf1 = new JTextField();
        tf2 = new JTextField();
        box = new JComboBox();
        box.setSelectedItem("General");
        box.addItem("General");
        box.addItem("Computor");
        box.addItem("Math&Sci");
        box.addItem("Photo");
        b1 = new JButton(" Insert ");
        this.ba = ba;
        ba1 = new bookAddhandler(this,ba);
        
        b1.addActionListener(ba1);
        p1.setLayout(new GridLayout(3,2));
        p1.add(l1);
        p1.add(tf1);
        p1.add(l2);
        p1.add(tf2);
        p1.add(l3);
        p1.add(box);
        p2.add(b1);
        
        f1.add(p1, BorderLayout.NORTH);
        f1.add(p2, BorderLayout.SOUTH);
        
        f1.pack();
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLocation(200, 300);
        f1.setVisible(true);
        
    }

    public JFrame getF1() {
        return f1;
    }

    public void setF1(JFrame f1) {
        this.f1 = f1;
    }

    public JPanel getP1() {
        return p1;
    }

    public void setP1(JPanel p1) {
        this.p1 = p1;
    }

    public JPanel getP2() {
        return p2;
    }

    public void setP2(JPanel p2) {
        this.p2 = p2;
    }

    public JLabel getL1() {
        return l1;
    }

    public void setL1(JLabel l1) {
        this.l1 = l1;
    }

    public JLabel getL2() {
        return l2;
    }

    public void setL2(JLabel l2) {
        this.l2 = l2;
    }

    public JLabel getL3() {
        return l3;
    }

    public void setL3(JLabel l3) {
        this.l3 = l3;
    }

    public JTextField getTf1() {
        return tf1;
    }

    public void setTf1(JTextField tf1) {
        this.tf1 = tf1;
    }

    public JTextField getTf2() {
        return tf2;
    }

    public void setTf2(JTextField tf2) {
        this.tf2 = tf2;
    }

    public JComboBox getBox() {
        return box;
    }

    public void setBox(JComboBox box) {
        this.box = box;
    }

    public JButton getB1() {
        return b1;
    }

    public void setB1(JButton b1) {
        this.b1 = b1;
    }
}
