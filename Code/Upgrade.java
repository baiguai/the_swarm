import java.awt.*;
import java.util.*;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.net.URL;

public class Upgrade
{
    // Upgrade Types:
    //  > 1 = shield
    
    // Properties
    private int upgradeType = -1;
    private boolean ready;
    private int x;
    private int y;
    private int width = 10;
    private int height = 10;
    private int dx;
    private int dy;
    private int rad;
    private int speed = 3;
    private Image img;
    private String upgradeImage = "";
    
    public int getUpgradeType() { return upgradeType; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public void setUpgradeType(int upgradeType)
    {
        this.upgradeType = upgradeType;
        configureUpgrade();
    }
    public void setX(int x)
    {
        this.x = x;
    }
    public void setY(int y)
    {
        this.y = y;
    }
    
    
    // Constructor
    public Upgrade(int upgradeType)
    {
        this.upgradeType = upgradeType;
        configureUpgrade();
    }
    
    
    // Core Methods
    public void update()
    {
        if (!ready) ready = true;
        
        x += dx;
        y += dy;
        
        if (upgradeType == 1) // shield
        {
            dy = speed;
            dx = 0;
        }
    }
    
    public void draw(Graphics2D g)
    {
        String imgSrc = upgradeImage;
        
        if (imgSrc == "") return;
        
        URL imgUrl = getClass().getClassLoader().getResource(imgSrc);
        if (imgUrl == null) 
        {
            System.err.println("Couldn't find file: " + imgSrc);
        } 
        else 
        {
            try {
                img = ImageIO.read(imgUrl);
                g.drawImage(img, x-(width/2), y+(height/2), null);
            } 
            catch (IOException ex) 
            {
                //ex.printStackTrace();
            }
        }
    }
    
    
    // General methods
    public void configureUpgrade()
    {
        Random rand = new Random();
        
        x = (int)rand.nextInt(GamePanel.WIDTH);
        if (x < width) x = 20;
        if (x > GamePanel.WIDTH - width) x = GamePanel.WIDTH - (width + 20);
        y = -(height + 10);
        
        if (upgradeType == 1) // shield
        {
            width = 8;
            height = 8;
            upgradeImage = "Assets/Images/Upgrade_Shield.png";
            speed = 2;
        }
    }
}




















