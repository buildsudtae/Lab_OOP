
import java.awt.*;
import javax.swing.*;

public class ChatDemo {

    private JFrame jf;
    private JPanel jp;
    private JTextArea jta;
    private JTextField jtf;
    private JButton jb1, jb2;
    private ActionHandler ac;

    public ChatDemo() {
        jf = new JFrame();
        jp = new JPanel();
        jta = new JTextArea();
        jtf = new JTextField();
        jb1 = new JButton("Submit");
        jb2 = new JButton("Reset");
        ac = new ActionHandler(this);

        jf.addWindowListener(ac);
        jb1.addActionListener(ac);
        jb2.addActionListener(ac);

        jta.setEditable(false);
        jta.setSize(20, 45);
        jtf.setSize(45, 0);
        jf.setLayout(new GridLayout(3, 1));
        jf.add(jta);
        jf.add(jtf);
        jp.add(jb1);
        jp.add(jb2);
        jf.add(jp);

        jf.setLocation(600, 200);
        jf.pack();
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setVisible(true);
    }

    public JFrame getJf() {
        return jf;
    }

    public void setJf(JFrame jf) {
        this.jf = jf;
    }

    public JPanel getJp() {
        return jp;
    }

    public void setJp(JPanel jp) {
        this.jp = jp;
    }

    public JTextArea getJta() {
        return jta;
    }

    public void setJta(JTextArea jta) {
        this.jta = jta;
    }

    public JTextField getJtf() {
        return jtf;
    }

    public void setJtf(JTextField jtf) {
        this.jtf = jtf;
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

    public ActionHandler getAc() {
        return ac;
    }

    public void setAc(ActionHandler ac) {
        this.ac = ac;
    }

    public static void main(String[] args) {
        ChatDemo m = new ChatDemo();
    }
}
