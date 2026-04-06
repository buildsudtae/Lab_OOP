import java.awt.*;
import javax.swing.*;
public class TextEditor {
    private JFrame f;
    private JTextArea ta;
    private JMenuBar mb;
    private JMenu m1;
    private JMenuItem mi1,mi2,mi3,mi4;
    private handler2 h;
    
    public TextEditor(){
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        f = new JFrame("Text Editor");
        ta = new JTextArea();
        mb = new JMenuBar();
        m1 = new JMenu("File");
        mi1 = new JMenuItem("New");
        mi2 = new JMenuItem("Open");
        mi3 = new JMenuItem("Save");
        mi4 = new JMenuItem("Close");
        h = new handler2(this);
        
        mi1.addActionListener(h);
        mi2.addActionListener(h);
        mi3.addActionListener(h);
        mi4.addActionListener(h);
        f.setJMenuBar(mb);
        mb.add(m1);
        m1.add(mi1);
        m1.add(mi2);
        m1.add(mi3);
        m1.addSeparator();
        m1.add(mi4);
        f.add(ta);
        
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setBounds(600, 300, 300, 300);
        f.setVisible(true);
    }
    public static void main(String[] args) {
        new TextEditor();
    }

    public JFrame getF() {
        return f;
    }

    public void setF(JFrame f) {
        this.f = f;
    }

    public JTextArea getTa() {
        return ta;
    }

    public void setTa(JTextArea ta) {
        this.ta = ta;
    }

    public JMenuBar getMb() {
        return mb;
    }

    public void setMb(JMenuBar mb) {
        this.mb = mb;
    }

    public JMenu getM1() {
        return m1;
    }

    public void setM1(JMenu m1) {
        this.m1 = m1;
    }

    public JMenuItem getMi1() {
        return mi1;
    }

    public void setMi1(JMenuItem mi1) {
        this.mi1 = mi1;
    }

    public JMenuItem getMi2() {
        return mi2;
    }

    public void setMi2(JMenuItem mi2) {
        this.mi2 = mi2;
    }

    public JMenuItem getMi3() {
        return mi3;
    }

    public void setMi3(JMenuItem mi3) {
        this.mi3 = mi3;
    }

    public JMenuItem getMi4() {
        return mi4;
    }

    public void setMi4(JMenuItem mi4) {
        this.mi4 = mi4;
    }

    public handler2 getH() {
        return h;
    }

    public void setH(handler2 h) {
        this.h = h;
    }
}
