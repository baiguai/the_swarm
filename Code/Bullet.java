import java.awt.*;

public class Bullet {
    // Properties
    private double x;
    private double y;
    private int r;
    private double dx;
    private double dy;
    private double rad;
    private double speed;
    private Color colorPrimary;
    
    public double getX() { return x; }
    public double getY() { return y; }
    public double getR() { return r; }
    
    // Constructor
    public Bullet(double angle, int x, int y) {
        this.x = x;
        this.y = y;
        r = 2;
        
        rad = Math.toRadians(angle);
        speed = 10;
        dx = Math.cos(rad) * speed;
        dy = Math.sin(rad) * speed;
        
        colorPrimary = Color.WHITE;
    }
    
    
    // Core Methods
    public boolean update() {
        x += dx;
        y += dy;
        
        if (x < -r || x > GamePanel.WIDTH + r ||
            y < -r || y > GamePanel.HEIGHT + r) {
                return true;
        }
        
        return false;
    }

    public void draw(Graphics2D g) {
        g.setColor(colorPrimary);
        g.fillOval((int) (x - r), (int) (y - r), 2 * r, 2 * r);
    }
}