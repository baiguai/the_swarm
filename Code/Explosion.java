import java.awt.*;

public class Explosion
{
    // Properties
    private double x;
    private double y;
    private int r;
    private int maxRadius;
    private int alpha = 128;
    
    // Constructor
    public Explosion(double x, double y, int r, int max)
    {
        this.x = x;
        this.y = y;
        this.r = r;
        this.maxRadius = max;
    }
    
    
    // Core Methods
    public boolean update()
    {
        r++;
        if (r >= maxRadius)
        {
            return true;
        }
        
        return false;
    }
    
    public void draw(Graphics2D g)
    {
        alpha -= 2;
        int alpha2 = 255;
        if (alpha < 118) alpha2 = alpha-50;
        if (alpha2 < 0) alpha2 = 0;
        
        if (alpha < 0) alpha = 0;
        if (alpha2 < 0) alpha2 = 0;
        
        g.setColor(new Color(255, 255, 255, alpha));
        g.drawOval((int) (x - r), (int) (y - r), 2 * r, 2 * r);
        g.setColor(new Color(255, 255, 255, alpha2));
        //g.fillOval((int) (x - r), (int) (y - r), 2 * r, 2 * r);
    }
}