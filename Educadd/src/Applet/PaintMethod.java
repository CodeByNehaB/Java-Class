import java.applet.Applet;
import java.awt.*;

public class PaintMethod extends Applet implements Runnable {
    int counter;
    Thread t;

    public void init(){
        counter =1;
        t = new Thread(this);
        t.start();
    }

    public void run(){
        try{
            while(true){
                repaint();
                Thread.sleep(5000);
                counter = counter +1;
                setBackground(Color.red);
            }
        }catch(InterruptedException e){

        }
    }

    public void update(Graphics g){
        paint(g);
    }

    public void paint(Graphics g){
         setBackground(Color.pink);
         showStatus("Paint and update method demo");
         if(counter % 2==0){
             g.drawString("Hello world", 100, counter);
         }else{
             g.drawString("change the color", 10, counter);
         }
    }
}

















/*paint ( ) method :
 It determines that what is done when any item is redrawn.
 It is called when anything needs to be redrawn

 repaint() method
 If in the middle of some other method you realize that appearance of the component
should change,then you should change the values of hte instance variables and call the
components repaint() method.
 This method tells that it sho

update() method:
• The system does not actually call the paint() method,actually update() called
directly by the system.
• The built in update procedure first fills in the entire component with a
background color.
 */