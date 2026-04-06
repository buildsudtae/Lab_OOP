
import java.awt.event.*;

public class ActionHandler2 implements ActionListener {

    private TellerGUI gui;

    public ActionHandler2(TellerGUI gui) {
        this.gui = gui;
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String command = ae.getActionCommand();
        int num1 = Integer.parseInt(gui.getT1().getText());
        int num2 = gui.getT2().getText().equals("")? 0:Integer.parseInt(gui.getT2().getText());
        if (command.equals("Deposite")) {
            num1 += num2;
            gui.getT1().setText(num1 + "");
        } 
        else if (command.equals("Withdraw")) {
            if (num1 - num2 >= 0) {
                num1 -= num2;
                gui.getT1().setText(num1 + "");
            }
        } 
        else if (command.equals("Exit")) {
            System.exit(0);
        }
    }
}
