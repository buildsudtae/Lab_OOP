
import java.awt.event.*;

public class ActionHandler implements ActionListener {
    
    private CalculatorSample gui;
    private String x = "";
    private String com = "";
    private String y = "";
    
    public ActionHandler(CalculatorSample gui){
        this.gui = gui;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if (command.equals("+")){
            if (y.equals("")){
                x = gui.getTf1().getText();
                gui.getTf1().setText("");
                com = command;
            }
            else{
                float n1 = Float.parseFloat(x);
                float n2 = Float.parseFloat(y);
                float ans = n1 + n2;
                x = String.valueOf(ans);
                gui.getTf1().setText(x);
                com = "+";
                y = "";
            }
        }
        else if (command.equals("-")){
            if (y.equals("")){
                x = gui.getTf1().getText();
                gui.getTf1().setText("");
                com = command;
            }
            else{
                float n1 = Float.parseFloat(x);
                float n2 = Float.parseFloat(y);
                float ans = n1 - n2;
                x = String.valueOf(ans);
                gui.getTf1().setText(x);
                com = "-";
                y = "";
            }
        }
        else if (command.equals("x")){
            if (y.equals("")){
                x = gui.getTf1().getText();
                gui.getTf1().setText("");
                com = command;
            }
            else{
                float n1 = Float.parseFloat(x);
                float n2 = Float.parseFloat(y);
                float ans = n1 * n1;
                x = String.valueOf(ans);
                gui.getTf1().setText(x);
                com = "x";
                y = "";
            }
        }
        else if (command.equals("/")){
            if (y.equals("")){
                x = gui.getTf1().getText();
                gui.getTf1().setText("");
                com = command;
            }
            else{
                float n1 = Float.parseFloat(x);
                float n2 = Float.parseFloat(y);
                float ans = n1 / n1;
                x = String.valueOf(ans);
                gui.getTf1().setText(x);
                com = "/";
                y = "";
            }
        }
        else if (command.equals("=")){
            if (com.equals("")){
                gui.getTf1().setText(x);
            }
            else{
                float n1 = Float.parseFloat(x);
                float n2 = Float.parseFloat(y);
                float ans = (float) 0.0;
                if (com.equals("+")){
                    ans = n1+n2;
                }
                else if (com.equals("-")){
                    ans = n1-n2;
                }
                else if (com.equals("x")){
                    ans = n1*n2;
                }
                else if (com.equals("/")){
                    ans = n1/n2;
                }
                x = String.valueOf(ans);
                gui.getTf1().setText(x);
                com = "";
                y = "";
            }
        }
        else if(command.equals("c")){
            x = "";
            y = "";
            com = "";
            gui.getTf1().setText("");
        }
        else{
            if (com.equals("")){
                x += command;
                gui.getTf1().setText(x);
            }
            else {
                y += command;
                gui.getTf1().setText(y);
            }
        }
    }

}
