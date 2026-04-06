import java.awt.*;
import  javax.swing.*;

class chatA{
    private JFrame f;
    private JPanel p;
    private JTextArea ta;
    private JTextField tf;
    private JButton b;
    private JScrollPane j;
    
    public chatA(){
        f = new JFrame();
        p = new JPanel();
        ta = new JTextArea();
        tf = new JTextField();
        b = new JButton("Send");
        
        ta.setEditable(false);
        j = new JScrollPane(ta);

        f.add(j);
        
        p.setLayout(new BorderLayout());
        p.add(tf);
        p.add(b,BorderLayout.EAST);
        f.add(p, BorderLayout.SOUTH);
        
        f.setBounds(200, 300, 300, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
    public static void main(String[] args) {
        new chatA();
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

    public JButton getB() {
        return b;
    }

    public void setB(JButton b) {
        this.b = b;
    }
}