import java.applet.Applet;
import java.awt.*;

public class GraphicMethod extends Applet {

    public void paint(Graphics g){
        g.drawLine(10,10,50,50);
       g.drawRect(10,60,40,30);
        g.clearRect(10,60,10,20);
        g.copyArea(10,10,50,50,100,100);
        g.fillRect(60,10, 30,80);
        g.setColor(Color.red);
        g.drawRoundRect(10,100,80,50,10,10);
        g.fillRoundRect(20,110,60,30,5,5);
        g.drawLine(100,10,230,140);
        g.drawLine(100,140,230,10);
        g.setColor(Color.green);
        g.drawOval(260,50,180,180);
        g.setColor(Color.black);
        g.fillOval(280,100,50,50);
        g.fillOval(350,100,50,50);
        g.setColor(Color.pink);
        g.fillArc(310,160,80,40,180,180);
    }
}
