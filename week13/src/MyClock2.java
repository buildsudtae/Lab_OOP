
import java.awt.*;
import javax.swing.*;

public class MyClock2 extends JLabel implements Runnable {

    private int sec;
    private int min;
    private int hour;
    private boolean status;

    public synchronized void checkStatus() {
        while (status) {
            try {
                this.wait();
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }

    public void pauseStatus() {
        status = true;
    }

    public synchronized void resumeStatus() {
        status = false;
        this.notify();
    }

    @Override
    public void run() {
        while (true) {
            checkStatus();
            setFont(new Font("Times New Roman", Font.PLAIN, 36));
            setHorizontalAlignment(SwingConstants.CENTER);
            setText(String.format("%02d:%02d:%02d", hour, min, sec));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
            sec++;
            if (sec > 59) {
                min++;
                sec = 0;
            } else if (min > 59) {
                hour++;
                min = 0;
            }
        }
    }

    public int getSec() {
        return sec;
    }

    public void setSec(int sec) {
        this.sec = sec;
    }

    public int getMin() {
        return min;
    }

    public void setMin(int min) {
        this.min = min;
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}