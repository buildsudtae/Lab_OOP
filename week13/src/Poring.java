
import java.awt.*;
import javax.swing.*;
import java.util.Random;
public class Poring {

    private JFrame jf;
    private JLabel jl1, jl2;
    private static int count;
    private ActionHandler1 ah;
    private Thread t;

    public Poring() {
        jf = new JFrame();
        String url = "poring.png";
        ImageIcon img = new ImageIcon(url);
        Image x = img.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        ImageIcon newImg = new ImageIcon(x);
        jl1 = new JLabel(newImg, SwingConstants.CENTER);
        jl2 = new JLabel(count + "    ", SwingConstants.LEFT);
        ah = new ActionHandler1(this);
        new Thread(() -> shakeFrame()).start();

        jl1.addMouseListener(ah);
        jf.add(jl1, BorderLayout.CENTER);
        jf.add(jl2, BorderLayout.EAST);

        jf.setResizable(false);
        Random random = new Random();
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int maxX = screenSize.width - jf.getWidth();
        int maxY = screenSize.height - jf.getHeight();
        int randomX = random.nextInt(maxX);
        int randomY = random.nextInt(maxY);
        jf.setLocation(randomX, randomY); 
        jf.setSize(100,100);
        jf.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        jf.setVisible(true);
    }

    public synchronized void shakeFrame() {
        try {
            while (true) {
                jf.setLocation(jf.getX() + 10, jf.getY());
                Thread.sleep(250);
                jf.setLocation(jf.getX() - 10, jf.getY());
                Thread.sleep(250);
            }
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
    }

    public JFrame getJf() {
        return jf;
    }

    public void setJf(JFrame jf) {
        this.jf = jf;
    }

    public JLabel getJl1() {
        return jl1;
    }

    public void setJl1(JLabel jl1) {
        this.jl1 = jl1;
    }

    public JLabel getJl2() {
        return jl2;
    }

    public void setJl2(JLabel jl2) {
        this.jl2 = jl2;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int aCount) {
        count = aCount;
    }

    public static void main(String[] args) {
        Poring m = new Poring();
    }

}
