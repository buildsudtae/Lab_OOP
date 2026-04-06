import java.awt.event.*;
public class ActionHandler2 implements ActionListener,WindowListener{
    private PoringConstructor gui;
    
    public ActionHandler2(PoringConstructor gui){
        this.gui = gui;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        Poring.setCount(Poring.getCount() + 1);
        Poring p = new Poring();
        p.getJl2().setText(Poring.getCount()+"    ");
    }
    @Override
    public void windowOpened(WindowEvent e) {}

    @Override
    public void windowClosing(WindowEvent e) {
        Poring.setCount(0);
        System.exit(0);
    }

    @Override
    public void windowClosed(WindowEvent e) {}

    @Override
    public void windowIconified(WindowEvent e) {}

    @Override
    public void windowDeiconified(WindowEvent e) {}

    @Override
    public void windowActivated(WindowEvent e) {}

    @Override
    public void windowDeactivated(WindowEvent e) {}
    
}
