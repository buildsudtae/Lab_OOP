import java.awt.*;
import javax.swing.*;
public class BookView {
    private JFrame f;
    private JPanel p1,p2,p3,p4,p5;
    private JLabel l1,l2,l3;
    private JTextField tf1,tf2,tf3;
    private JComboBox box;
    private JButton b1,b2,b3,b4,b5;
    private bookViewHandler bv;
    private Bookarr ba;
    
    public BookView(){
        f = new JFrame("build");
        l1 = new JLabel("   Name");
        l2 = new JLabel("   Price");
        l3 = new JLabel("   Type");
        tf1 = new JTextField();
        tf2 = new JTextField();
        tf3 = new JTextField("0");
        box = new JComboBox();
        box.setSelectedItem("General");
        box.addItem("General");
        box.addItem("Computor");
        box.addItem("Math&Sci");
        box.addItem("Photo");
        b1 = new JButton(" <<< ");
        b2 = new JButton(" >>> ");
        b3 = new JButton(" Add ");
        b4 = new JButton(" Update ");
        b5 = new JButton(" Delete ");
        p1 = new JPanel();
        p2 = new JPanel();
        p3 = new JPanel();
        p4 = new JPanel();
        p5 = new JPanel();
        ba = new Bookarr();
        bv = new bookViewHandler(this,ba);
        
        f.addWindowListener(bv);
        b1.addActionListener(bv);
        b2.addActionListener(bv);
        b3.addActionListener(bv);
        b4.addActionListener(bv);
        b5.addActionListener(bv);
        tf3.setEditable(false);
        p1.setLayout(new GridLayout(3,2));
        p1.add(l1);
        p1.add(tf1);
        p1.add(l2);
        p1.add(tf2);
        p1.add(l3);
        p1.add(box);
        
        p2.setLayout(new GridLayout(1,3,5,5));
        p2.add(b1);
        p2.add(tf3);
        p2.add(b2);
        p5.add(p2);
        
        p3.add(b3);
        p3.add(b4);
        p3.add(b5);
        
        p4.setLayout(new BorderLayout());
        p4.add(p5, BorderLayout.NORTH);
        p4.add(p3, BorderLayout.SOUTH);
        f.add(p1, BorderLayout.CENTER);
        f.add(p4, BorderLayout.SOUTH);
        
        f.setBounds(600, 300, 300,200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
    public static void main(String[] args) {
        new BookView();
    }

    public JFrame getF() {
        return f;
    }

    public void setF(JFrame f) {
        this.f = f;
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

    public JPanel getP3() {
        return p3;
    }

    public void setP3(JPanel p3) {
        this.p3 = p3;
    }

    public JPanel getP4() {
        return p4;
    }

    public void setP4(JPanel p4) {
        this.p4 = p4;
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

    public JTextField getTf3() {
        return tf3;
    }

    public void setTf3(JTextField tf3) {
        this.tf3 = tf3;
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

    public JButton getB2() {
        return b2;
    }

    public void setB2(JButton b2) {
        this.b2 = b2;
    }

    public JButton getB3() {
        return b3;
    }

    public void setB3(JButton b3) {
        this.b3 = b3;
    }

    public JButton getB4() {
        return b4;
    }

    public void setB4(JButton b4) {
        this.b4 = b4;
    }

    public JButton getB5() {
        return b5;
    }

    public void setB5(JButton b5) {
        this.b5 = b5;
    }

    public JPanel getP5() {
        return p5;
    }

    public void setP5(JPanel p5) {
        this.p5 = p5;
    }
}
