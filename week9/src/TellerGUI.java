
import java.awt.*;
import javax.swing.*;

public class TellerGUI {

    private JFrame b1;
    private JPanel p1, p2;
    private JLabel l1, l2;
    private JTextField t1, t2;
    private JButton c1, c2, c3;
    private ActionHandler2 at;

    public TellerGUI() {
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
        at = new ActionHandler2(this);

        c1.addActionListener(at);
        c2.addActionListener(at);
        c3.addActionListener(at);

        p1.setLayout(new GridLayout(2, 2));
        t1.setEditable(false);
        p1.add(l1);
        p1.add(t1);
        p1.add(l2);
        p1.add(t2);
        p2.add(c1);
        p2.add(c2);
        p2.add(c3);
        b1.add(p1, BorderLayout.NORTH);
        b1.add(p2);

        b1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        b1.pack();
        b1.setLocation(600, 200);
        b1.setVisible(true);
    }

    public JFrame getB1() {
        return b1;
    }

    public void setB1(JFrame b1) {
        this.b1 = b1;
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

    public JTextField getT1() {
        return t1;
    }

    public void setT1(JTextField t1) {
        this.t1 = t1;
    }

    public JTextField getT2() {
        return t2;
    }

    public void setT2(JTextField t2) {
        this.t2 = t2;
    }

    public JButton getC1() {
        return c1;
    }

    public void setC1(JButton c1) {
        this.c1 = c1;
    }

    public JButton getC2() {
        return c2;
    }

    public void setC2(JButton c2) {
        this.c2 = c2;
    }

    public JButton getC3() {
        return c3;
    }

    public void setC3(JButton c3) {
        this.c3 = c3;
    }

    public ActionHandler2 getAt() {
        return at;
    }

    public void setAt(ActionHandler2 at) {
        this.at = at;
    }

    public static void main(String[] args) {
        new TellerGUI();
    }
}
