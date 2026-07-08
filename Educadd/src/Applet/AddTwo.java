import java.applet.*;
import java.awt.*;

public class AddTwo extends Applet {

    int a = 10;
    int b = 20;
    int sum;


    public void init() {
        sum = a + b;
    }

    public void paint(Graphics g) {
        g.drawString("First Number: " + a, 20, 20);
        g.drawString("Second Number: " + b, 20, 40);
        g.drawString("Sum: " + sum, 20, 60);
    }
}
