import java.awt.*;
import java.util.*;

public class Enemy {
    // Properties
    private double x;
    private double y;
    private int r;
    
    private double dx;
    private double dy;
    private double rad;
    private double speed;
    private boolean berserker = false;
    private boolean bouncer = false;
    private boolean diveBomb = false;
    private int diveBombSpeed = 5;
    private int passes = 0;
    
    private int health;
    private int type;
    private int rank;
    
    private int alpha = 255;
    private Color colorStandard_01 = new Color(255, 255, 80, alpha);
    private Color colorDetail_01 = new Color(255, 128, 10, alpha);
    private ArrayList<Rectangle> blocks;
    private ArrayList<Rectangle> detailBlocks;
    
    private boolean ready;
    private boolean isHit;
    private boolean dead;
    private int deathCurrentR = 0;
    private int deathMaxR = 100;
    
    public double getX() { return x; }
    public double getY() { return y; }
    public int getR() { return r; }
    public int getWidth() { return r*2; }
    public int getHeight() { return r*2; }
    public int getBlockWidth() { return r/4; }
    public int getBlockHeight() { return r/4; }
    public int getType() { return type; }
    public int getRank() { return rank; }
    public int getPoints() {
        int points = 10;
        
        if (type == 2) points = (25 + rank);
        if (type == 3) points = (20 + rank);
        if (type == 5) points = (50 + rank);
        
        if (diveBomb) points += 10;
        
        return points;
    }
    public boolean getDiveBomb()
    {
        return diveBomb;
    }
    public void setDiveBomb(boolean diveBomb)
    {
        this.diveBomb = diveBomb;
    }
    
    
    // Constructor
    public Enemy(int type, int rank, double x, double y) 
    {
        this.type = type;
        this.rank = rank;
        blocks = new ArrayList<Rectangle>();
        detailBlocks = new ArrayList<Rectangle>();
        Random rand = new Random();
        int speedAdjust = 1;
        
        if (GamePanel.waveNumber > 5) speedAdjust = 2;
        if (GamePanel.waveNumber > 10) speedAdjust = 3;
        if (GamePanel.waveNumber > 15) speedAdjust = 4;
        if (GamePanel.waveNumber > 20) speedAdjust = 4;
        
        // default enemy
        if (type == 1) 
        {
            if (rank == 1) {
                speed = (rand.nextInt(3) + 1);
                int bounce = rand.nextInt(10);
                if (bounce > 8) bouncer = true;
                r = 4;
                health = 1;
            }
        }
        if (type == 2)
        {
            if (rank == 1) {
                speed = (rand.nextInt(3) + 1);
                int bounce = rand.nextInt(10);
                if (bounce > 8) bouncer = true;
                r = 4;
                health = 2;
            }
        }
        if (type == 3) 
        {
            if (rank == 1) {
                speed = 8;
                berserker = true;
                bouncer = true;
                r = 4;
                health = 1;
            }
        }
        if (type == 4) 
        {
            if (rank == 1) {
                speed = (rand.nextInt(3) + 2);
                int bounce = rand.nextInt(10);
                if (bounce > 8) bouncer = true;
                r = 4;
                health = 1;
            }
        }
        if (type == 5) 
        {
            if (rank == 1) {
                speed = diveBombSpeed;
                bouncer = true;
                r = 4;
                health = 1;
            }
        }
        
        this.x = x;
        this.y = y;
        
        double angle = Math.random() * 140 + 20;
        rad = Math.toRadians(angle);
        
        setSpeed();
        
        ready = false;
        dead = false;
        isHit = false;
    }
    
    
    // Core Methods
    public void update()
    {
        if (!ready) ready = true;

        if (!bouncer && diveBomb)
        {
            if (GamePanel.player.movement.getX() < x)
            {
                dx -= 1;
            }
            else
            {
                dx += 1;
            }
        }

        x += dx;
        y += dy;
        
        if (x < r && dx < 0) dx = Math.abs(dx);
        if (y < r && dy < 0) dy = Math.abs(dy);
        if (x > GamePanel.WIDTH - r && dx > 0) dx = -Math.abs(dx);
        
        if (bouncer)
        {
            if (y > GamePanel.HEIGHT - r && dy > 0) 
            {
                int tmp = 1;
                if (dx < 0) tmp = -1;
                setSpeed();
                dy = -Math.abs(dy);
                dx = dx*tmp;
                if (diveBomb && !berserker && health > 0)
                {
                    bouncer = false;
                }
            }
        }
        else
        {
            if (y > GamePanel.HEIGHT - r && dy > 0)
            {
                passes++;
                
                if (passes > 3) 
                {
                    health = 1;
                    diveBomb = true;
                }
                
                setSpeed();
                y = -getHeight();
                if (diveBomb && health > 0)
                {
                    x = GamePanel.player.movement.getX();
                }
            }
        }
    }
    
    public void draw(Graphics2D g)
    {
        updateBlocks();
        if (health < 1)
        {
            if (alpha > 10) alpha -= 10;
            else alpha = 0;
        }
        
        if (health < 1)
        {
            g.setColor(new Color(255, 255, 255, alpha));
        }
        else
        {
            g.setColor(colorStandard_01);
        }
        
        for (int i = 0; i < blocks.size(); i++)
        {
            Rectangle rect = blocks.get(i);
            g.fillRect((int)rect.getX(), (int)rect.getY(), (int)rect.getWidth(), (int)rect.getHeight());
        }
        
        if (((dy > 0 && dy < GamePanel.HEIGHT - 30) || berserker) && diveBomb)
        {
            int alpha = 0;
            
            for (int i = 0; i < detailBlocks.size(); i++)
            {
                alpha += speed;
                if (alpha > 255) alpha = 255;
                
                g.setColor(new Color(255, 0, 0, alpha));
                
                Rectangle rect = detailBlocks.get(i);
                g.fillRect((int)rect.getX(), (int)rect.getY(), (int)rect.getWidth(), (int)rect.getHeight());
            }
        }
        
        if (health > 0 && berserker)
        {
            g.setColor(new Color(255, 255, 255, 90));
            g.drawOval((int)x-(getWidth() + r/2), (int)y-(r + r / 2) - 3, getWidth() + r, getHeight() + r);
        }
    }
    
    
    // Methods
    public boolean isBerserker()
    {
        return berserker;
    }
    
    public boolean isHit()
    {
        return (health < 1);
    }
    public boolean isDead()
    {
        if (health < 1 && alpha == 0) 
        {
            dead = true;
        }
        return dead;
    }
    public void hit()
    {
        health--;
        
        if (isHit())
        {
            setDiveBomb(false);
        }
        
        if (health == 1 && type == 2)
        { 
            setDiveBomb(true);
            setSpeed();
        }
        if (health == 1 && type == 3)
        {
            setDiveBomb(true);
            setSpeed();
        }
    }
    
    public void setSpeed()
    {
        if (diveBomb)
        {
            dx = Math.cos(rad) * diveBombSpeed;
            dy = Math.sin(rad) * diveBombSpeed;
            
            if (type == 2)
            {
                dx = 1;
                if (GamePanel.player.movement.getX() < x) dx = -dx;
            }
        }
        else
        {
            dx = Math.cos(rad) * speed;
            dy = Math.sin(rad) * speed;
        }
    }
    
    
    public void updateBlocks()
    {
        blocks.clear();
        
        if (health > 0)
        {
            for (int i = 0; i < detailBlocks.size(); i++)
            {
                if (detailBlocks.size() > 50)
                {
                    detailBlocks.remove(i);
                    i--;
                }
                else
                {
                    break;
                }
            }
            
            if ((dy > 0 || berserker) || diveBomb)
            {
                detailBlocks.add(new Rectangle((int)x-(getWidth()/2)-getBlockWidth()/2, (int)y - getBlockHeight()*4, getBlockWidth(), getBlockHeight()));
                detailBlocks.add(new Rectangle((int)x-(getWidth()/2)+getBlockWidth()/2, (int)y - getBlockHeight()*4, getBlockWidth(), getBlockHeight()));
            }
            
            blocks.add(new Rectangle((int)x-(getWidth()/2), (int)y - getBlockHeight()*3, getBlockWidth(), getBlockHeight()));
            blocks.add(new Rectangle((int)x-(getWidth()/2)-getBlockWidth(), (int)y - getBlockHeight()*3, getBlockWidth(), getBlockHeight()));
            blocks.add(new Rectangle((int)x-(getWidth()/2)+getBlockWidth(), (int)y - getBlockHeight()*3, getBlockWidth(), getBlockHeight()));
            blocks.add(new Rectangle((int)x-(getWidth()/2)-getBlockWidth()*2, (int)y - getBlockHeight()*3, getBlockWidth(), getBlockHeight()));
            blocks.add(new Rectangle((int)x-(getWidth()/2)+getBlockWidth()*2, (int)y - getBlockHeight()*3, getBlockWidth(), getBlockHeight()));
            blocks.add(new Rectangle((int)x-(getWidth()/2)-getBlockWidth()*2, (int)y - getBlockHeight()*4, getBlockWidth(), getBlockHeight()));
            blocks.add(new Rectangle((int)x-(getWidth()/2)+getBlockWidth()*2, (int)y - getBlockHeight()*4, getBlockWidth(), getBlockHeight()));
            blocks.add(new Rectangle((int)x-(getWidth()/2), (int)y - getBlockHeight(), getBlockWidth(), getBlockHeight()));
        }
        else
        {
            deathCurrentR++;
            if (deathCurrentR >= deathMaxR) deathCurrentR = deathMaxR;
            
            if (alpha > 0)
            {
                blocks.add(new Rectangle((int)x-(getWidth()/2), (int)y-deathCurrentR, getBlockWidth(), getBlockHeight()));
                blocks.add(new Rectangle((int)x-(getWidth()/2)-getBlockWidth()-deathCurrentR, (int)y-deathCurrentR, getBlockWidth(), getBlockHeight()));
                blocks.add(new Rectangle((int)x-(getWidth()/2)+getBlockWidth()+deathCurrentR, (int)y-deathCurrentR, getBlockWidth(), getBlockHeight()));
                blocks.add(new Rectangle((int)x-(getWidth()/2)-getBlockWidth()*2-deathCurrentR, (int)y-getBlockHeight()+deathCurrentR, getBlockWidth(), getBlockHeight()));
                blocks.add(new Rectangle((int)x-(getWidth()/2)+getBlockWidth()*2+deathCurrentR, (int)y-getBlockHeight()+deathCurrentR, getBlockWidth(), getBlockHeight()));
            }
        }
    }
}































































