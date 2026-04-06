import javax.swing.*;
import java.awt.*;
public class MyFrame2 {
    private JFrame f;
    private MyClock2 mc;
    private Thread t;
    private pause p;
    
    public MyFrame2(){
        f = new JFrame();
        mc = new MyClock2();
        t = new Thread(mc);
        p = new pause(mc);
        
        t.start();
        f.add(mc);
        mc.addMouseListener(p);
        f.setBounds(600,200,200,200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
    public static void main(String[] args) {
        new MyFrame2();
    }
}
