import java.applet.Applet;
import java.awt.*;

public class ClassDemo extends Applet {


    public void paint(Graphics g)
    {
        g.fillRect(180,70,18,400);
        g.setColor(Color.orange);
        g.fillRect(200,70,150,40);
        g.setColor(Color.white);
        g.fillRect(200,120,150,40);
        g.setColor(Color.green);
        g.fillRect(200,150,150,40);
        g.setColor(Color.blue);
        g.fillOval(260,110,40,40);
        g.setColor(Color.gray);
        g.fillRect(90,470,200,20);
        g.fillRect(60,490,260,20);
        g.drawString("National Flag",100,40);
    }
}













/*
Method of applet -
 1. Image getImage(URL url): Used to retrieve an Image identified by
URL
2.AudioClip getAudioClip(URL url): Used to retrieve Audioclip object that is
identified by URL.
3.Void play(URL url): If an audioThe play method is used to
play an audio clip
4 void init( ), void start()
void stop(), void destroy( ) :Used to implement each of four life
cycles stages of an applet.
5. boolean isActive() :Return true if applet has been started
else return false if it has been stopped
6.AppletContext getAppletContext(): Used to obtain AppletContextObject
associated with an applet
7. String getAppletInfo(): Returns a string object that provides
information about applet. this includes
version, copyright and ownership data
as well as applet specific data.
8. URL getCodeBase() : Returns base URL specifying the
applet’s location.
9. URL getDocumentBase(): returns the URL of the HTML document
in which the applet is contained
10. String getParameter(String paramname):Used to obtain parameter data that is
passed to an applet in an HTML
file.returns null if parameters not found.
11.  void showStatus(String str) : Used to display a status message in the
status window of the browser or
appletviewer.


AppletContext Interface -
It defines methods that allow an applet to access the context in which it is being run.
AppletContext interface is accessed using getAppletContext() method of Applet class.


1. Enumeration getApplets()
Advance Java Programming (3360701) Unit-1 Java applet
Government Polytechnic, Ahmedabad Page 1
2. Applet getApplet(String name)
3. AudioClip getAudioClip(URL url)
4. Image getImage(URL url)
5. void showDocument(URL url)
6. void showDocument(URL url ,String str)
7. void showStatus(String str)


Simple Applet method:

Method Description
1
void drawString(String message, int x,int y)

To output a string to an Applet.
2
void setBackground(Color colorname)
e.g. setBackground(Color.red)
To set the back ground of a applet
window
3
void setForeground(Color colorname)
e.g. setForeground(Color.pink)
To set the foreground color of an
applet window.
4
Color getBackground() To obtain the current settings for the
background color.
5
Color getForeground() To obtain the current settings for the
foreground.
6
Applet getApplet(String name) To obtain the applet specified by
given name from the current applet
context.
7
void showStatus(String status) To display the status message in the
status bar of applet window.
8
URL getDocumentBase() To obtain the directory of the current
browsers page.
9
URL getCodeBase() To obtain the directory from which
the applet’s class file was loaded.

*/