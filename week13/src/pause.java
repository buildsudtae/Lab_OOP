import java.awt.event.*;
public class pause implements MouseListener{
    private MyClock2 mc2 = new MyClock2();
    
    public pause(MyClock2 mc2){
        this.mc2 = mc2;
    }
    @Override
    public void mouseClicked(MouseEvent e) {
        if (!mc2.isStatus()){
            mc2.pauseStatus();
        }
        else{
            mc2.resumeStatus();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}
    
}
