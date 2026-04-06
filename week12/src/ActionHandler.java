
import java.awt.event.*;
import java.io.*;
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;

public class ActionHandler implements ActionListener, WindowListener {

    private ChatDemo chat;
    private File file = new File("ChatDemo.dat");
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");

    public ActionHandler(ChatDemo chat) {
        this.chat = chat;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String command = ae.getActionCommand();
        if (command.equals("Submit")) {
            String message = chat.getJtf().getText();
            String Time = dtf.format(LocalDateTime.now());
            chat.getJta().append(Time + ":" + message + "\n");
            chat.getJtf().setText("");
        } else if (command.equals("Reset")) {
            chat.getJta().setText("");
            chat.getJtf().setText("");
        }
    }

    @Override
    public void windowOpened(WindowEvent e) {
        if (file.exists()) {
            try (FileInputStream fin = new FileInputStream(file); DataInputStream din = new DataInputStream(fin);) {
                String word = din.readUTF();
                if (!word.isEmpty()) {
                    chat.getJta().append(word);
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    @Override
    public void windowClosing(WindowEvent e) {
        try (FileOutputStream fout = new FileOutputStream(file); DataOutputStream dout = new DataOutputStream(fout);) {
            dout.writeUTF(chat.getJta().getText());
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        System.exit(0);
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

    @Override
    public void windowClosed(WindowEvent e) {
    }

}
