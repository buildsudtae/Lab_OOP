
import java.awt.*;
import javax.swing.*;

public class StudentView {

    private JFrame jf;
    private JPanel jp1, jp2;
    private JLabel jlb1, jlb2, jlb3;
    private JTextField jtf1, jtf2, jtf3;
    private JButton jb1, jb2;
    private ActionHandler2 at;

    public StudentView() {
        jf = new JFrame();
        jp1 = new JPanel();
        jp2 = new JPanel();
        jlb1 = new JLabel("ID:");
        jlb2 = new JLabel("Name:");
        jlb3 = new JLabel("Money:");
        jtf1 = new JTextField();
        jtf2 = new JTextField();
        jtf3 = new JTextField();
        jb1 = new JButton("Deposit");
        jb2 = new JButton("Withdraw");
        at = new ActionHandler2(this);

        jp1.setLayout(new GridLayout(3, 2));
        jtf3.setEditable(false);
        jf.addWindowListener(at);
        jb1.addActionListener(at);
        jb2.addActionListener(at);

        jp1.add(jlb1);
        jp1.add(jtf1);
        jp1.add(jlb2);
        jp1.add(jtf2);
        jp1.add(jlb3);
        jp1.add(jtf3);
        jp2.add(jb1);
        jp2.add(jb2);
        jf.add(jp1, BorderLayout.NORTH);
        jf.add(jp2, BorderLayout.CENTER);

        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.pack();
        jf.setLocation(600, 200);
        jf.setVisible(true);
    }

    public JFrame getJf() {
        return jf;
    }

    public void setJf(JFrame jf) {
        this.jf = jf;
    }

    public JPanel getJp1() {
        return jp1;
    }

    public void setJp1(JPanel jp1) {
        this.jp1 = jp1;
    }

    public JPanel getJp2() {
        return jp2;
    }

    public void setJp2(JPanel jp2) {
        this.jp2 = jp2;
    }

    public JLabel getJlb1() {
        return jlb1;
    }

    public void setJlb1(JLabel jlb1) {
        this.jlb1 = jlb1;
    }

    public JLabel getJlb2() {
        return jlb2;
    }

    public void setJlb2(JLabel jlb2) {
        this.jlb2 = jlb2;
    }

    public JLabel getJlb3() {
        return jlb3;
    }

    public void setJlb3(JLabel jlb3) {
        this.jlb3 = jlb3;
    }

    public JTextField getJtf1() {
        return jtf1;
    }

    public void setJtf1(JTextField jtf1) {
        this.jtf1 = jtf1;
    }

    public JTextField getJtf2() {
        return jtf2;
    }

    public void setJtf2(JTextField jtf2) {
        this.jtf2 = jtf2;
    }

    public JTextField getJtf3() {
        return jtf3;
    }

    public void setJtf3(JTextField jtf3) {
        this.jtf3 = jtf3;
    }

    public JButton getJb1() {
        return jb1;
    }

    public void setJb1(JButton jb1) {
        this.jb1 = jb1;
    }

    public JButton getJb2() {
        return jb2;
    }

    public void setJb2(JButton jb2) {
        this.jb2 = jb2;
    }

    public ActionHandler2 getAt() {
        return at;
    }

    public void setAt(ActionHandler2 at) {
        this.at = at;
    }

    public static void main(String[] args) {
        StudentView m = new StudentView();
    }

}
