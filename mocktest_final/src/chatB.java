import java.awt.*;
import  javax.swing.*;

class chatB{
    private JFrame f;
    private JPanel p;
    private JTextArea ta;
    private JTextField tf;
    private JButton b1;
    
    public chatB(){
        f = new JFrame();
        p = new JPanel();
        ta = new JTextArea();
        tf = new JTextField();
        b1 = new JButton("Send");
        
        ta.setEditable(false);
        f.add(ta);
        
        p.setLayout(new BorderLayout());
        p.add(tf);
        p.add(b1,BorderLayout.EAST);
        f.add(p, BorderLayout.SOUTH);
        
        f.setBounds(500, 300, 300, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
    public static void main(String[] args) {
        new chatB();
    }

    public JFrame getF() {
        return f;
    }

    public void setF(JFrame f) {
        this.f = f;
    }

    public JPanel getP() {
        return p;
    }

    public void setP(JPanel p) {
        this.p = p;
    }

    public JTextArea getTa() {
        return ta;
    }

    public void setTa(JTextArea ta) {
        this.ta = ta;
    }

    public JTextField getTf() {
        return tf;
    }

    public void setTf(JTextField tf) {
        this.tf = tf;
    }

    public JButton getB1() {
        return b1;
    }

    public void setB1(JButton b1) {
        this.b1 = b1;
    }
}