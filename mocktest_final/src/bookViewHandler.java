import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class bookViewHandler implements ActionListener, WindowListener{

    private BookView gui;
    private Bookarr ba;
    private File f = new File("build.dat");

    public bookViewHandler(BookView gui, Bookarr ba) {
        this.gui = gui;
        this.ba = ba;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String com = e.getActionCommand();
        int index = Integer.parseInt(this.gui.getTf3().getText());

        if (com.equals(" <<< ")) {
            if (index > 0) {
                index--;
                updateBookInfo(index);
            }
        } else if (com.equals(" >>> ")) {
            if (index < ba.getArr().size() - 1) {
                index++;
                updateBookInfo(index);
            }
        } else if (com.equals(" Add ")) {
            BookAdd b = new BookAdd(ba);
            new bookAddhandler(b, ba);
        } else if (com.equals(" Update ")) {
            Book b = new Book(
                this.gui.getTf1().getText(),
                Double.parseDouble(this.gui.getTf2().getText()),
                (String) this.gui.getBox().getSelectedItem()
            );
            ba.addBook(b, index);
            JOptionPane.showMessageDialog(null, "Update Successful", "Update Command", JOptionPane.DEFAULT_OPTION);
        } else if (com.equals(" Delete ")) {
            ba.delBook(index);
            JOptionPane.showMessageDialog(null, "Delete Successful", "Delete Command", JOptionPane.DEFAULT_OPTION);
            if (index >= ba.getArr().size()) {
                index = ba.getArr().size() - 1;
            }
            updateBookInfo(index);
        }
    }

    private void updateBookInfo(int index) {
        this.gui.getTf3().setText(String.valueOf(index));
        if (index >= 0 && index < ba.getArr().size()) {
            Book book = ba.getArr().get(index);
            this.gui.getTf1().setText(book.getName());
            this.gui.getTf2().setText(String.valueOf(book.getPrice()));
            this.gui.getBox().setSelectedItem(book.getType());
        } else {
            this.gui.getTf1().setText("");
            this.gui.getTf2().setText("");
            this.gui.getBox().setSelectedItem("General");
        }
    }

    @Override
    public void windowOpened(WindowEvent e) {
        if(f.exists()){
            try(ObjectInputStream oin = new ObjectInputStream(new FileInputStream(f));){
                ba = (Bookarr) oin.readObject();
                System.out.println("buildin");
            } catch(IOException ex){
                ex.printStackTrace();
            } catch (ClassNotFoundException ex) {
                ex.printStackTrace();
            }
        }
    }

    @Override
    public void windowClosing(WindowEvent e) {
        try(ObjectOutputStream oout = new ObjectOutputStream(new FileOutputStream(f));){
            oout.writeObject(ba);
            System.out.println("buildout");
        }catch(IOException ex){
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
}
