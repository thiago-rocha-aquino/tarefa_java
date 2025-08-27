package tela;

import controle.controler;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;
import javax.imageio.ImageIO;

// Tela 1: Splash Screen
public class Splash extends Frame{
     Image splashImage;
     Label text;

    public Splash(controler controler){

        try {
            splashImage = ImageIO.read(new File("src/742311.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        setTitle("splash screen");
        setLayout(new FlowLayout());
        setSize(400, 400);
        setVisible(true);
        setLocationRelativeTo(null);

        text = new Label("TODO LIST");
        add(text);


        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                controler.onSplashConcluida();
            }
        }, 5000);
    }
    public void paint(Graphics g){
        g.drawImage(splashImage, 0, 0,getWidth(), getHeight(), null);


    }


}




