import java.awt.*;
import java.io.*;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import java.awt.event.*;
import java.time.LocalDateTime;

class handler implements ActionListener, WindowListener{
    private chatA gui1;
    private chatB gui2;
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    private File f = new File("dee.dat");
    public handler(){
        gui1 = new chatA();
        gui2 = new chatB();
        gui1.getB().addActionListener(this);
        gui2.getB1().addActionListener(this);
        gui1.getF().addWindowListener(this);
        gui2.getF().addWindowListener(this);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        JButton com = (JButton) e.getSource();
        if (com.equals(gui1.getB())){
            String message = gui1.getTf().getText();
            String time = dtf.format(LocalDateTime.now());
            gui1.getTa().append(time+" A (You) : "+message+"\n");
            gui2.getTa().append(time+" A : "+message+"\n");
            gui1.getTf().setText("");
        }
        else{
            String message = gui2.getTf().getText();
            String time = dtf.format(LocalDateTime.now());
            gui1.getTa().append(time+" B : "+message+"\n");
            gui2.getTa().append(time+" B (You) : "+message+"\n");
            gui2.getTf().setText("");
        }
                
    }

    @Override
    public void windowOpened(WindowEvent e) {
        if (f.exists()){
            try(DataInputStream din = new DataInputStream(new FileInputStream(f));){
                String m1 = din.readUTF();
                String m2 = din.readUTF();
                gui1.getTa().setText(m1);
                gui2.getTa().setText(m2);
            } catch (IOException ex){
                ex.printStackTrace();
            }
        }
    }

    @Override
    public void windowClosing(WindowEvent e) {
        try(DataOutputStream dout = new DataOutputStream(new FileOutputStream(f));){
            dout.writeUTF(gui1.getTa().getText());
            dout.writeUTF(gui2.getTa().getText());
        } catch (IOException ex){
            ex.printStackTrace();
        }
    }

    @Override
    public void windowClosed(WindowEvent e) {
    }

    @Override
    public void windowIconified(WindowEvent e) {
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
    }

    @Override
    public void windowActivated(WindowEvent e) {
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
    }
    public static void main(String[] args) {
        new handler();
    }
}