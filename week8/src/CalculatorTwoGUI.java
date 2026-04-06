
import java.awt.*;
import javax.swing.*;

public class CalculatorTwoGUI {

    private JFrame b1;
    private JPanel p1;
    private JTextField t1;
    private JButton c1;
    private JButton c2;
    private JButton c3;
    private JButton c4;
    private JButton c5;
    private JButton c6;
    private JButton c7;
    private JButton c8;
    private JButton c9;
    private JButton c10;
    private JButton c11;
    private JButton c12;
    private JButton c13;
    private JButton c14;
    private JButton c15;
    private JButton c16;

    public CalculatorTwoGUI() {
        b1 = new JFrame("My Calculator");
        p1 = new JPanel();
        t1 = new JTextField();
        c1 = new JButton("7");
        c2 = new JButton("8");
        c3 = new JButton("9");
        c4 = new JButton("+");
        c5 = new JButton("4");
        c6 = new JButton("5");
        c7 = new JButton("6");
        c8 = new JButton("-");
        c9 = new JButton("1");
        c10 = new JButton("2");
        c11 = new JButton("3");
        c12 = new JButton("x");
        c13 = new JButton("0");
        c14 = new JButton("c");
        c15 = new JButton("=");
        c16 = new JButton("/");

        b1.add(t1, BorderLayout.NORTH);
        p1.setLayout(new GridLayout(4, 4));
        p1.add(c1);
        p1.add(c2);
        p1.add(c3);
        p1.add(c4);
        p1.add(c5);
        p1.add(c6);
        p1.add(c7);
        p1.add(c8);
        p1.add(c9);
        p1.add(c10);
        p1.add(c11);
        p1.add(c12);
        p1.add(c13);
        p1.add(c14);
        p1.add(c15);
        p1.add(c16);
        b1.add(p1);

        b1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        b1.pack();
        b1.setVisible(true);
    }
    public static void main(String[] args) {
        new CalculatorTwoGUI();
    }
}
