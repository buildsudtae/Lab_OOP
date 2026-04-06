import java.awt.*;
import javax.swing.*;
import java.util.Calendar;

public class MyFrame {
    private JFrame f;
    private MyClock clock;
    private Thread t;
    
    public MyFrame(){
        f = new JFrame();
        clock = new MyClock();
        t = new Thread(clock);
        
        t.start();
        f.add(clock);
        f.setBounds(600,200,200,200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
    public static void main(String[] args) {
        MyFrame m = new MyFrame(); 
    }
}
