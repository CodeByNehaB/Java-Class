import java.applet.Applet;
import java.awt.Graphics;
import java.awt.Image;
import java.applet.AudioClip;
import java.net.URL;

public class ImageAudioApplet extends Applet {

   Image img;
   AudioClip audio;

   public void init(){
       try{
           URL imgURL = getDocumentBase();
           img = getImage(imgURL, "images.jpg");

           URL audioUrl = getDocumentBase();
           audio = getAudioClip(audioUrl, "sound.mp3");
       }catch(Exception e){
           System.out.println("Error  loading msg");
       }
   }

   public void paint(Graphics g){
       g.drawImage(img, 50,50 , this);
   }

   public void start(){
       audio.play();
   }



}
