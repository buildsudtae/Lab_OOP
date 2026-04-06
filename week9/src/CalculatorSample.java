
import java.awt.*;
import javax.swing.*;

class CalculatorSample {

    private JFrame fr;
    private JPanel pn1;
    private JTextField tf1;
    private JButton bt1, bt2, bt3, bt4, bt5, bt6, bt7, bt8, bt9, bt10, bt11, bt12, bt13, bt14, bt15, bt16;
    private ActionHandler at;

    public CalculatorSample() {
        fr = new JFrame("My Calculator");
        pn1 = new JPanel();
        tf1 = new JTextField();
        bt1 = new JButton("7");
        bt2 = new JButton("8");
        bt3 = new JButton("9");
        bt4 = new JButton("+");
        bt5 = new JButton("4");
        bt6 = new JButton("5");
        bt7 = new JButton("6");
        bt8 = new JButton("-");
        bt9 = new JButton("1");
        bt10 = new JButton("2");
        bt11 = new JButton("3");
        bt12 = new JButton("x");
        bt13 = new JButton("0");
        bt14 = new JButton("c");
        bt15 = new JButton("=");
        bt16 = new JButton("/");
        at = new ActionHandler(this);

        bt1.addActionListener(at);
        bt2.addActionListener(at);
        bt3.addActionListener(at);
        bt4.addActionListener(at);
        bt5.addActionListener(at);
        bt6.addActionListener(at);
        bt7.addActionListener(at);
        bt8.addActionListener(at);
        bt9.addActionListener(at);
        bt10.addActionListener(at);
        bt11.addActionListener(at);
        bt12.addActionListener(at);
        bt13.addActionListener(at);
        bt14.addActionListener(at);
        bt15.addActionListener(at);
        bt16.addActionListener(at);

        tf1.setEditable(false);
        fr.add(tf1, BorderLayout.NORTH);
        pn1.setLayout(new GridLayout(4, 4));
        pn1.add(bt1);
        pn1.add(bt2);
        pn1.add(bt3);
        pn1.add(bt4);
        pn1.add(bt5);
        pn1.add(bt6);
        pn1.add(bt7);
        pn1.add(bt8);
        pn1.add(bt9);
        pn1.add(bt10);
        pn1.add(bt11);
        pn1.add(bt12);
        pn1.add(bt13);
        pn1.add(bt14);
        pn1.add(bt15);
        pn1.add(bt16);
        fr.add(pn1);

        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fr.setBounds(600, 200, 300, 300);
        fr.setVisible(true);
    }

    public JFrame getFr() {
        return fr;
    }

    public void setFr(JFrame fr) {
        this.fr = fr;
    }

    public JPanel getPn1() {
        return pn1;
    }

    public void setPn1(JPanel pn1) {
        this.pn1 = pn1;
    }

    public JTextField getTf1() {
        return tf1;
    }

    public void setTf1(JTextField tf1) {
        this.tf1 = tf1;
    }

    public JButton getBt1() {
        return bt1;
    }

    public void setBt1(JButton bt1) {
        this.bt1 = bt1;
    }

    public JButton getBt2() {
        return bt2;
    }

    public void setBt2(JButton bt2) {
        this.bt2 = bt2;
    }

    public JButton getBt3() {
        return bt3;
    }

    public void setBt3(JButton bt3) {
        this.bt3 = bt3;
    }

    public JButton getBt4() {
        return bt4;
    }

    public void setBt4(JButton bt4) {
        this.bt4 = bt4;
    }

    public JButton getBt5() {
        return bt5;
    }

    public void setBt5(JButton bt5) {
        this.bt5 = bt5;
    }

    public JButton getBt6() {
        return bt6;
    }

    public void setBt6(JButton bt6) {
        this.bt6 = bt6;
    }

    public JButton getBt7() {
        return bt7;
    }

    public void setBt7(JButton bt7) {
        this.bt7 = bt7;
    }

    public JButton getBt8() {
        return bt8;
    }

    public void setBt8(JButton bt8) {
        this.bt8 = bt8;
    }

    public JButton getBt9() {
        return bt9;
    }

    public void setBt9(JButton bt9) {
        this.bt9 = bt9;
    }

    public JButton getBt10() {
        return bt10;
    }

    public void setBt10(JButton bt10) {
        this.bt10 = bt10;
    }

    public JButton getBt11() {
        return bt11;
    }

    public void setBt11(JButton bt11) {
        this.bt11 = bt11;
    }

    public JButton getBt12() {
        return bt12;
    }

    public void setBt12(JButton bt12) {
        this.bt12 = bt12;
    }

    public JButton getBt13() {
        return bt13;
    }

    public void setBt13(JButton bt13) {
        this.bt13 = bt13;
    }

    public JButton getBt14() {
        return bt14;
    }

    public void setBt14(JButton bt14) {
        this.bt14 = bt14;
    }

    public JButton getBt15() {
        return bt15;
    }

    public void setBt15(JButton bt15) {
        this.bt15 = bt15;
    }

    public JButton getBt16() {
        return bt16;
    }

    public void setBt16(JButton bt16) {
        this.bt16 = bt16;
    }

    public ActionHandler getAt() {
        return at;
    }

    public void setAt(ActionHandler at) {
        this.at = at;
    }

    public static void main(String[] args) {
        CalculatorSample m = new CalculatorSample();
    }
}
