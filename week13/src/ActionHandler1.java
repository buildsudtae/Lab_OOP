
import java.awt.event.*;
public class ActionHandler1 implements MouseListener {
    private Poring gui;
    public ActionHandler1(Poring gui){
        this.gui = gui;
    }
    @Override
    public void mouseClicked(MouseEvent e) {
        gui.getJf().dispose();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        
    }

    @Override
    public void mouseExited(MouseEvent e) {
    
    }
}