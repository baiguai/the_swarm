import javax.swing.JFrame;
import java.awt.*;
import java.awt.image.*;
import java.util.*;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.net.URL;

/*
    PRIMARY GAME CLASS
        This class creates the game's window, and sets its mouse pointer
        and icon and loads the games contents - found in GamePanel.java
*/
public class Game
{
    public static void main(String[] args)
    {
        // Create the Game Window
        JFrame window = new JFrame("THE SWARM");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set the Window's Icon
        Image img;
        URL imgUrl = Game.class.getResource("Assets/Images/Icon_Main.png");
        if (imgUrl == null) 
        {
            System.err.println("Couldn't find file: Icon_Main.png");
        } 
        else 
        {
            try {
                img = ImageIO.read(imgUrl);
                window.setIconImage(img);
            } 
            catch (IOException ex) 
            {
                //ex.printStackTrace();
            }
        }

        // Load the Game Contents
        window.setContentPane(new GamePanel());

        // Hide the Mouse Pointer
        BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
        Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(cursorImg, new Point(0, 0), "blank cursor");
        window.getContentPane().setCursor(blankCursor);


        window.pack();
        window.setVisible(true);
    }
}
