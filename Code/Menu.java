import java.awt.*;
import java.awt.image.*;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.net.URL;

public class Menu
{
    // Properties
    private int gameWidth;
    private int gameHeight;
    
    
    // Constructor
    public Menu(int gameWidth, int gameHeight)
    {
        this.gameWidth = gameWidth;
        this.gameHeight = gameHeight;
    }
    
    
    // Core Methods
    public void update()
    {
        
    }
    
    public void draw(Graphics2D g)
    {
        Color c;
        c = new Color(255, 255, 255, 128);
        int x = 100;
        int y = 30;

        Image img;
        URL imgUrl = getClass().getClassLoader().getResource("Assets/Images/Title.png");
        if (imgUrl == null) 
        {
            System.err.println("Couldn't find file: Title.png");
        } 
        else 
        {
            try {
                img = ImageIO.read(imgUrl);
                g.drawImage(img, x, y, null);
            } 
            catch (IOException ex) 
            {
                //ex.printStackTrace();
            }
        }
        
        String s2 = "";
        int length2 = 0;
        
        x = gameWidth / 2 - 180;
        y += 65;
        
        imgUrl = getClass().getClassLoader().getResource("Assets/Images/Splash.png");
        if (imgUrl == null) 
        {
            System.err.println("Couldn't find file: Splash.png");
        } 
        else 
        {
            try {
                img = ImageIO.read(imgUrl);
                g.drawImage(img, x, y, null);
                y += 250;
            } 
            catch (IOException ex) 
            {
                //ex.printStackTrace();
            }
        }

        x = 30;
        imgUrl = getClass().getClassLoader().getResource("Assets/Images/Menu.png");
        if (imgUrl == null) 
        {
            System.err.println("Couldn't find file: Menu.png");
        } 
        else 
        {
            try {
                img = ImageIO.read(imgUrl);
                g.drawImage(img, x, y, null);
                y += 240;
            } 
            catch (IOException ex) 
            {
                //ex.printStackTrace();
            }
        }

        g.setFont(new Font("Verdana", Font.PLAIN, 11));
        s2 = "copyright(c)2015  baiguai";
        length2 = (int)g.getFontMetrics().getStringBounds(s2, g).getWidth();
        g.setColor(new Color(255, 255, 255, 200));
        g.drawString(s2, gameWidth - (length2 + 30), y);
    }
}