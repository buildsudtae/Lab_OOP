
import java.awt.event.*;
import java.io.*;

public class ActionHandler2 implements ActionListener, WindowListener {

    private StudentView gui;
    private Student s = new Student();
    private File file = new File("StudentM.dat");

    public ActionHandler2(StudentView gui) {
        this.gui = gui;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if (command.equals("Deposit")) {
            this.s.setMoney(this.s.getMoney() + 100);
            gui.getJtf3().setText(String.valueOf(this.s.getMoney()));
        } else if (command.equals("Withdraw")) {
            this.s.setMoney(this.s.getMoney() - 100);
            gui.getJtf3().setText(String.valueOf(this.s.getMoney()));
        }
    }

    @Override
    public void windowOpened(WindowEvent e) {
        if (file.exists()) {
            try (FileInputStream fin = new FileInputStream(file); ObjectInputStream oin = new ObjectInputStream(fin)) {
                Student write = (Student) oin.readObject();
                s.setMoney(write.getMoney());
                this.gui.getJtf1().setText(String.valueOf(write.getID()));
                this.gui.getJtf2().setText(write.getName());
                this.gui.getJtf3().setText(String.valueOf(write.getMoney()));
            } catch (IOException | ClassNotFoundException ex) {
                ex.printStackTrace();
            }
        }
    }

    @Override
    public void windowClosing(WindowEvent e) {
        try (FileOutputStream fout = new FileOutputStream(file); ObjectOutputStream oout = new ObjectOutputStream(fout);) {
            s.setID(Integer.parseInt(this.gui.getJtf1().getText()));
            s.setName(this.gui.getJtf2().getText());
            s.setMoney(Integer.parseInt(this.gui.getJtf3().getText()));
            oout.writeObject(s);
        } catch (IOException ex) {
            ex.printStackTrace();
        } finally {
            System.exit(0);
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

}
