import java.applet.*;
import java.awt.*;
import java.applet.*;

public class MyApplet extends Applet {
    String str ;
    public void init()
    {
        str= getParameter("string");
        if(str==null)
            str="java";
        str="hello" + str;
    }

        public void paint(Graphics g){
            g.drawString("Hello World", 10, 20);
        }


}

/* Applet tag -
 Applet tag is one of the html this tag is used to do following -
   1. To give the name of the already created applet to the web browser or applet viewer for execution
   2. to define the size of the applet output
   <applet code= "name.class" width="" height=" "></applet>

   // syntax to create applet in html
Attribute of the Applet tag
   < APPLET
[CODEBASE= codebase_URL]
CODE=AppletfileName.class
[ALT = Alternate_text ]
[Name = applet_instance_name ]
 WIDTH = Pixels
 HEIGHT = Pixels
[ ALIGN= Alignment]
[ VSPACE = Pixels ]
[ HSPACE = Pixles]
>
[ <PARAM NAME=name1 VALUE= value1 >]
[ <PARAM NAME=name2 VALUE= value2 >]
..............
</APPLET>

Attribute of Applet Tag
1
CODE=AppletfileName.class
(necessary)
Specifies the name of the applet class to be
loaded.
It is the name of already compiled .class file in
which the executable java byte code for the applet is
stored.
2
CODEBASE= codebase_URL
(Optional)
Specifies URL of the directory in which the applet
resides.(must used in remote applet)
3 WIDTH = Pixels
HEIGHT = Pixels(necessary)
Specify width and height of the space on the
HTML page that will be reserved for applet.
4
Name = applet_instance_name
(Optional)
A name for the other applet on the page may refer
to this applet. This facilitates inter applet
communication.
5
[ ALIGN= Alignment]
(Optional)
Alignment of applet on page:
Values for alignment are:
(TOP, BOTTOM, LEFT, RIGHT MIDDLE,ABSMIDDLE,ABSBOTTOM,
TEXTTOP,BASELINE )
6
[ VSPACE = Pixels ]
(Optional)
It specifies amount of vertical blank space the
browser should leave surrounding the applet.
it is Used only when ALIGN some vertical
alignment is specified with the ALIGN attribute
7
[ HSPACE = Pixels]
(Optional)
It is Used only when ALIGN is set to LEFT or
RIGHT, It specifies amount of horizontal blank
space the browser should leave surrounding the
applet.
8
[ALT = Alternate_text ]
(Optional)
Non _java browser will display this text where the
applet would normally go.


<PARAM ...> tag is used to supply user defined parameters to applet
Parameters are passed to an applet when applet is loaded.

 */
