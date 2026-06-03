import java.awt.*;

public class Movement
{
    // Properties
    private boolean isPlayer;
    private int gameHeight;
    private int gameWidth;
    private double x;
    private double y;
    private double height;
    private double width;
    private double dx;
    private double dy;
    private double baseSpeed;
    private double speedX;
    private double speedY;
    private boolean movingLeft; // the directional booleans are for player objects, it makes the movement smoother
    private boolean movingRight;
    private boolean movingUp;
    private boolean movingDown;
    private boolean bounceX = true; // if true the object will bounce off the sides of the window
    private boolean bounceY = true; // if true the object will bounce off the top/bottom of the window
    private boolean boundX = true; // if true will override bounce - object will stop at the sides of the window
    private boolean boundY = true; // if true will override bounce - object will stop at the top/bottom of the window
    private double gravity = 0;
    private double drag = 0;
    private double rad;
    
    public double getX() { return x; }
    public double getY() { return y; }
    public int getWidth() { return (int)width; }
    public int getHeight() { return (int)height; }
    public int getLeft() { return (int)x - (int)(width / 2); }
    public int getRight() { return (int)x + (int)(width / 2); }
    public int getTop() { return (int)y - (int)(height / 2); }
    public int getBottom() { return (int)y + (int)(height / 2); }
    public double getDX() 
    {
        if (dx == 0)
        {
            return dx;
        }
        else
        {
            return dx * speedX;
        }
    }
    public double getDY() 
    {
        if (dy == 0)
        {
            return dy;
        }
        else
        {
            return dy * speedY;
        }
    }
    
    public void setIsPlayer(boolean isPlayer) { this.isPlayer = isPlayer; }
    public void setGameWidth(int gameWidth) { this.gameWidth = gameWidth; }
    public void setGameHeight(int gameHeight) { this.gameHeight = gameHeight; }
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
    public void setDX(double dx) { this.dx = dx; }
    public void setDY(double dy) { this.dy = dy; }
    public void setSpeed(double speed)
    {
        baseSpeed = speed;
        speedX = speed;
        speedY = speed;
    }
    public void setSpeedY(double speedY) { this.speedY = speedY; }
    public void setSpeedX(double speedX) { this.speedX = speedX; }
    public void setBaseSpeed(double baseSpeed) { this.baseSpeed = baseSpeed; }
    public void setMovingLeft(boolean b) { 
        movingLeft = b;
    }
    public void setMovingRight(boolean b) { 
        movingRight = b;
    }
    public void setMovingUp(boolean b) { 
        movingUp = b;
    }
    public void setMovingDown(boolean b) { 
        movingDown = b;
    }
    public void setBounce(boolean bounce)
    {
        bounceX = bounce;
        bounceY = bounce;
        if (bounce)
        {
            boundX = false;
            boundY = false;
        }
    }
    public void setBound(boolean bound)
    {
        boundX = bound;
        boundY = bound;
        if (bound)
        {
            bounceX = false;
            bounceY = false;
        }
    }
    public void setBounceX(boolean bounceX)
    {
        this.bounceX = bounceX;
        if (bounceX)
        {
            boundX = false;
        }
    }
    public void setBounceY(boolean bounceY)
    {
        this.bounceY = bounceY;
        if (bounceY)
        {
            boundY = false;
        }
    }
    public void setBoundX(boolean boundX)
    {
        this.boundX = boundX;
        if (boundX)
        {
            bounceX = false;
        }
    }
    public void setBoundY(boolean boundY)
    {
        this.boundY = boundY;
        if (boundY)
        {
            bounceY = false;
        }
    }
    public void setGravity(double gravity) { this.gravity = gravity; }
    public void setRandomAngle(boolean randomAngle)
    {
        if (randomAngle)
        {
            double angle = Math.random() * 140 + 20;
            rad = Math.toRadians(angle);
            
            dx = Math.cos(rad);
            if (dx == 0) dx = 0.5;
            dy = Math.sin(rad);
        }
    }
    
    // Constructor
    public Movement() { }
    public Movement(int gameWidth, int gameHeight)
    {
        this.gameWidth = gameWidth;
        this.gameHeight = gameHeight;
    }
    public Movement(int gameWidth, int gameHeight, double x, double y, double width, double height, double baseSpeed, boolean randomAngle)
    {
        this.gameWidth = gameWidth;
        this.gameHeight = gameHeight;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.baseSpeed = baseSpeed;
        speedX = baseSpeed;
        speedY = baseSpeed;
        
        if (randomAngle)
        {
            double angle = Math.random() * 140 + 20;
            rad = Math.toRadians(angle);
            
            dx = Math.cos(rad);
            if (dx == 0) dx = 0.5;
            dy = Math.sin(rad);
        }
    }
    
    // Core Methods
    public void update()
    {
        if (isPlayer)
        {
            if (movingLeft) dx = -1;
            if (movingRight) dx = 1;
            if (movingUp) dy = -1;
            if (movingDown)dy = 1;
        }
        
        if (boundX && getLeft() < 0 && getDX() < 0) setDX(0);
        if (boundY && getTop() < 0 && getDY() < 0) setDY(0);
        if (boundX && getRight() > gameWidth && getDX() > 0) setDX(0);
        if (boundY && getBottom() > gameHeight && getDY() > 0) setDY(0);
        
        x += getDX();
        y += getDY();
        
        if (isPlayer)
        {
            dx = 0;
            dy = 0;
        }
        else
        {
            if (bounceX && getLeft() < 0 && getDX() < 0) setDX(Math.abs(dx));
            if (bounceY && getTop() < 0 && getDY() < 0) setDY(Math.abs(dy));
            if (bounceX && getRight() > gameWidth && getDX() > 0) setDX(-Math.abs(dx));
            if (bounceY && getBottom() > gameHeight && getDY() > 0) setDY(-Math.abs(dy));
            
            if (gravity > 0)
            {
                if (getDY() >= 0) 
                {   
                    speedY += gravity;
                }
                if (getDY() < 0) 
                {
                    speedY -= (gravity);
                }
                
                if (speedY < 0)
                {
                    speedY = 0;
                }
                
                if (speedY == 0 && y < gameHeight - getHeight())
                {
                    setDY(Math.abs(dy));
                    speedY = 0.5;               
                }
                
                if (speedY == 0 && y >= gameHeight - getHeight())
                {
                    speedX -= drag;
                    if (speedX < 0)
                    {
                        speedX = 0;
                    }
                }
            }
        }
    }
}