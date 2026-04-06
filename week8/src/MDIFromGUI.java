import java.awt.*;
import javax.swing.*;

public class MDIFromGUI {
    private JFrame f1;
    private JMenuBar mb1;
    private JMenu m1,m2,m3,m4;
    private JMenuItem mi1,mi2,mi3,mi4,mi5;
    private JDesktopPane d1;
    private JInternalFrame in1,in2,in3;
    
    public MDIFromGUI(){
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        f1 = new JFrame("SubMenuItem Demo");
        mb1 = new JMenuBar();
        m1 = new JMenu("File");
        m2 = new JMenu("Edit");
        m3 = new JMenu("View");
        m4 = new JMenu("New");
        mi1 = new JMenuItem("Open");
        mi2 = new JMenuItem("Save");
        mi3 = new JMenuItem("Exit");
        mi4 = new JMenuItem("Window");
        mi5 = new JMenuItem("Message");
        d1 = new JDesktopPane();
        in1 = new JInternalFrame("Appilcation 1",true,true,true,true);
        in2 = new JInternalFrame("Appilcation 1",true,true,true,true);
        in3 = new JInternalFrame("Appilcation 1",true,true,true,true);
        
        in1.setVisible(true);
        in1.setBounds(0, 0, 200, 100);
        in2.setVisible(true);
        in2.setBounds(10, 10, 200, 100);
        in3.setVisible(true);
        in3.setBounds(20, 20, 200, 100);
        f1.add(d1);
        d1.add(in1);
        d1.add(in2);
        d1.add(in3);
        mb1.add(m1);
        mb1.add(m2);
        mb1.add(m3);
        f1.setJMenuBar(mb1);
        m1.add(m4);
        m1.add(mi1);
        m1.addSeparator();
        m1.add(mi2);
        m1.addSeparator();
        m1.add(mi3);
        m4.add(mi4);
        m4.addSeparator();
        m4.add(mi5);
        
        
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setSize(500,500);
        f1.setVisible(true);
    }
    public static void main(String[] args) {
        new MDIFromGUI();
    }
}
