import java.applet.*;
import java.awt.*;
import java.awt.event.*;

public class SumNumber extends Applet implements ActionListener{

// with user input of graphics


 // object name
        TextField t1, t2, t3;
        Button b;

        public void init() {
          // with constructor create object
            t1 = new TextField(10);
            t2 = new TextField(10);
            t3 = new TextField(10);

            b = new Button("Add");

            add(new Label("First Number:"));
            add(t1);

            add(new Label("Second Number:"));
            add(t2);

            add(b);

            add(new Label("Sum:"));
            add(t3);

            b.addActionListener(this);
        }

        public void actionPerformed(ActionEvent e) {

            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());

            int sum = a + b;

            t3.setText(String.valueOf(sum));
        }
    }

