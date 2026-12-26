package My_Hotel_Management_System;

import javax.swing.*;
// jfram buildin
public class splash extends JFrame {
    splash(){
        // Imageicon we use for add an image from our system
        // we have to give the path
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/splash.gif"));
        JLabel label = new JLabel(imageIcon);
        // give the same location
        label.setBounds(0,0,858,685);
        add(label);

        //as layout is selected border layout by default so i want to change it, for that i have to set this as null
        setLayout(null);
        // where i want the location of frame
        setLocation(300,80);
        // here i set the frame size
        setSize(858,685);
        setVisible(true);

        // how much time we wants to show the image on the display screen
        try{
            //enter in milliseconds 5000 = 5 seconds
            Thread.sleep(5000);
            //  screen will turn off if not write then the screen will not turn off
            setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
      new splash();
    }
}
