
import java.awt.event.*;
import java.io.*;
import javax.swing.JFileChooser;

public class handler2 implements ActionListener {

    private TextEditor gui;

    public handler2(TextEditor gui) {
        this.gui = gui;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String com = e.getActionCommand();
        if (com.equals("New")) {
            this.gui.getTa().setText("");
        } else if (com.equals("Close")) {
            System.exit(0);
        } else if (com.equals("Open")) {
            JFileChooser fc = new JFileChooser();
            int returnValue = fc.showOpenDialog(this.gui.getF());
            if (returnValue == JFileChooser.APPROVE_OPTION) {
                File f = fc.getSelectedFile();
                try (BufferedReader reader = new BufferedReader(new FileReader(f))) {
                    this.gui.getTa().setText("");
                    String line;
                    while ((line = reader.readLine()) != null) {
                        this.gui.getTa().append(line + "\n");
                    }
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        } else if (com.equals("Save")) {
            JFileChooser fc = new JFileChooser();
            int returnValue = fc.showOpenDialog(this.gui.getF());
            if (returnValue == JFileChooser.APPROVE_OPTION) {
                File f = fc.getSelectedFile();
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(f))) {
                    writer.write(this.gui.getTa().getText());
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }
}
