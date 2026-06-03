import java.awt.*;
import java.util.*;

// https://www.youtube.com/watch?v=415mu8_fKPM

public class Stars
{
    // Properties
    public int[] starsX;
    public int[] starsY;
    public int[] starsDistantX;
    public int[] starsDistantY;
    private final int MAX_STARS = 70;
    private final int MAX_STARS_DISTANT = 110;
    private int waitTime = 0;
    private int interval = 2;
    private int waitTimeDistant = 0;
    private int intervalDistant = 8;


    // Constructor
    public Stars()
    {
        Random r = new Random();
        
        starsX = new int[MAX_STARS];
        starsY = new int[MAX_STARS];
        
        starsDistantX = new int[MAX_STARS_DISTANT];
        starsDistantY = new int[MAX_STARS_DISTANT];
        
        for (int i = 0; i < MAX_STARS; i++)
        {
            int starX = r.nextInt(GamePanel.WIDTH);
            int starY = r.nextInt(GamePanel.HEIGHT);
            
            starsX[i] = starX;
            starsY[i] = starY;
        }
        
        for (int i = 0; i < MAX_STARS_DISTANT; i++)
        {
            int starDistantX = r.nextInt(GamePanel.WIDTH);
            int starDistantY = r.nextInt(GamePanel.HEIGHT);
            
            starsDistantX[i] = starDistantX;
            starsDistantY[i] = starDistantY;
        }
    }


    // Core Methods
    public void update()
    {
        if (waitTime == interval)
        {
            waitTime = 0;

            for (int i = 0; i < MAX_STARS; i++)
            {
                starsY[i]++;
                if (starsY[i] > GamePanel.HEIGHT) starsY[i] = -2;
            }
        }
        
        waitTime++;
        
        if (waitTimeDistant == intervalDistant)
        {
            waitTimeDistant = 0;

            for (int i = 0; i < MAX_STARS_DISTANT; i++)
            {
                starsDistantY[i]++;
                if (starsDistantY[i] > GamePanel.HEIGHT) starsDistantY[i] = -2;
            }
        }
        
        waitTimeDistant++;
    }
    
    public void draw(Graphics2D g)
    {
        g.setColor(Color.LIGHT_GRAY);
        
        for (int i = 0; i < MAX_STARS; i++)
        {
            int x = starsX[i];
            int y = starsY[i];
            
            g.fillOval(x, y, 1, 1);
        }
        
        g.setColor(Color.DARK_GRAY);
        
        for (int i = 0; i < MAX_STARS_DISTANT; i++)
        {
            int x = starsDistantX[i];
            int y = starsDistantY[i];
            
            g.fillOval(x, y, 1, 1);
        }
    }
}