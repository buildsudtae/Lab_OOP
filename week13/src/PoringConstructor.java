import java.awt.*;
import javax.swing.*;
public class PoringConstructor {
    private JFrame f1;
    private JButton bt1;
    private ActionHandler2 at;
    
    public PoringConstructor(){
        f1 = new JFrame();
        bt1 = new JButton("Add");
        at = new ActionHandler2(this);
        f1.addWindowListener(at);
        bt1.addActionListener(at);
        
        f1.setLayout(new FlowLayout());
        f1.add(bt1);
        
        f1.pack();
        f1.setLocation(600, 100);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setVisible(true);
    }
    public static void main(String[] args) {
        PoringConstructor m = new PoringConstructor();
    }
}
