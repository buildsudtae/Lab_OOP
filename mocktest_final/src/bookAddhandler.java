
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class bookAddhandler implements ActionListener {

    private BookAdd gui;
    private Bookarr ba;

    public bookAddhandler(BookAdd gui, Bookarr ba) {
        this.gui = gui;
        this.ba = ba;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String com = e.getActionCommand();

        if (com.equals(" Insert ")) {
            try {
                String name = this.gui.getTf1().getText().trim();
                double price = Double.parseDouble(this.gui.getTf2().getText());
                String type = (String) this.gui.getBox().getSelectedItem();

                if (!name.isEmpty()) {
                    Book b = new Book(name, price, type);
                    ba.addBook(b);
                    gui.getF1().dispose();
                    JOptionPane.showMessageDialog(null, "Insert Successful", "Success", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Invalid price format!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
