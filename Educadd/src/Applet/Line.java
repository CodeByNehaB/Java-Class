import java.applet.*;
import java.awt.*;
/*
Stub:
A stub is a small piece of code that provides the linkage between your applet and
the web browser.

Graphics class is contained in java.awt.Graphics and it includes methods for
drawing types of shapes or text in variety of fonts.
 Every applet has its own area of the screen known as canvas. where it creates its
display

*/
import java.applet.Applet;
import java.awt.Graphics;
public class Line extends Applet {

        public void paint(Graphics g) {

            // Face (skin color)
            g.setColor(new Color(255, 220, 180));
            g.fillOval(100, 50, 80, 80);

            // Hair
            g.setColor(Color.BLACK);
            g.fillArc(95, 40, 90, 60, 0, 180);

            // Eyes
            g.setColor(Color.WHITE);
            g.fillOval(115, 70, 10, 10);
            g.fillOval(150, 70, 10, 10);

            g.setColor(Color.BLACK);
            g.fillOval(118, 73, 5, 5);
            g.fillOval(153, 73, 5, 5);

            // Smile
            g.setColor(Color.RED);
            g.drawArc(120, 90, 40, 20, 180, 180);

            // Body (dress)
            g.setColor(Color.PINK);
            g.fillRect(120, 130, 40, 70);

            // Arms
            g.setColor(new Color(255, 220, 180));
            g.drawLine(140, 150, 110, 180);
            g.drawLine(140, 150, 170, 180);

            // Legs
            g.drawLine(140, 200, 120, 250);
            g.drawLine(140, 200, 160, 250);
        }
    }

