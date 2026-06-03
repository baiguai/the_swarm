import java.awt.*;
import java.util.*;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.net.URL;

public class Player 
{
    // Properties
    public Movement movement;
    private int lives = 3;
    private boolean firing;
    private int maxBullets = 5;
    private long firingTimer;
    private long firingDelay;
    private boolean recovering;
    public int shieldHealth = 0;
    public int maxShieldHealth = 2;
    private long recoveryTimer;
    private int score;
    private int xLifeScore;
    private int xLifeMark = 800;
    private int maxLives = 4;
    private boolean oneUp = false;
    private Color colorStandard;
    private Color colorStandardDetail;
    private Color colorCockpit;
    private Color colorHurt;
    private Color colorHurtDetail;
    private ArrayList<Rectangle> blocks;
    private ArrayList<Rectangle> detailBlocks;
    private Image img;
    private String playerImg = "Assets/Images/Player.png";
    private String playerImgHurt = "Assets/Images/PlayerHurt.png";
    private String shieldImg = "Assets/Images/Shield.png";
    private Sound lazer = new Sound("Assets/Sounds/Lazer.wav");
    private Sound oneUpSound = new Sound("Assets/Sounds/OneUp.wav");
    
    public int getBlockWidth() { return (int)movement.getWidth(); }
    public int getBlockHeight() { return (int)movement.getHeight(); }
    public int getMaxBullets() { return maxBullets; }
    public int getLives() { return lives; }
    public int getMaxLives() { return maxLives; }
    public int getShieldHealth() { return shieldHealth; }
    public int getMaxShieldHealth() { return maxShieldHealth; }
    public int getScore() { return score; }
    public boolean isRecovering() { return recovering; }
    public void setFiring(boolean b) { firing = b; }
    public boolean getOneUp() { return oneUp; }
    public void setOneUp(boolean oneUp)
    {
        this.oneUp = oneUp;
    }
    
    
    // Constructor
    public Player() 
    {
        movement = new Movement(GamePanel.WIDTH, GamePanel.HEIGHT, GamePanel.WIDTH / 2, GamePanel.HEIGHT - 40, 16, 16, 6, false);
        movement.setIsPlayer(true);
        movement.setSpeedY(0);
        movement.setBound(true);
        
        blocks = new ArrayList<Rectangle>();
        detailBlocks = new ArrayList<Rectangle>();
        
        colorStandard = Color.WHITE;
        colorCockpit = new Color(0, 100, 255, 180);
        colorStandardDetail = Color.GRAY;
        colorHurt = Color.RED;
        colorHurtDetail = Color.RED.darker();
        
        firing = false;
        firingTimer = System.nanoTime();
        firingDelay = 200;
        
        recovering = false;
        recoveryTimer = 0;
        
        score = 0;
        xLifeScore = 0;
    }


    // Core Methods
    public void update() 
    {
        movement.update();
        
        if (firing) 
        {
            long elapsed = (System.nanoTime() - firingTimer) / 1000000;
            if (elapsed > firingDelay && GamePanel.bullets.size() < maxBullets)
            {
                GamePanel.bullets.add(new Bullet(270, (int)movement.getX(), (int)movement.getY())); // fire straight up
                lazer.playSound();
                firingTimer = System.nanoTime();
            }
        }
        
        if (recovering)
        {
            long elapsed = (System.nanoTime() - recoveryTimer) / 1000000;
            if (elapsed > 2000)
            {
                recovering = false;
                recoveryTimer = 0;
            }
        }
    }
    
    public void draw(Graphics2D g)
    {
        buildPlayer(g);
    }
    
    
    // Methods
    public void addToScore(int i) 
    {
        score += i;
        xLifeScore += i;
        
        if (xLifeScore >= xLifeMark)
        {
            lives++;
            xLifeScore = 0;
            oneUp = true;

            oneUpSound.playSound();
        }
        
        if (lives > maxLives) lives = maxLives;
    }
    
    public void loseLife() 
    {
        if (!GamePanel.isDev) lives--;
        recovering = true;
        recoveryTimer = System.nanoTime();
    }
    
    public void hitShield()
    {
        shieldHealth--;
        if (shieldHealth < 0) shieldHealth = 0;
    }
    
    // Draw the player
    public void buildPlayer(Graphics2D g)
    {
        drawPlayer(movement.getX(), movement.getY(), movement.getWidth(), movement.getHeight(), g);
    }
    
    public void drawPlayer(double x, double y, int width, int height, Graphics2D g)
    {
        String imgSrc = playerImg;
        
        if (isRecovering() && width == movement.getWidth()) 
        {
            imgSrc = playerImgHurt;
        }
        
        URL imgUrl = getClass().getClassLoader().getResource(imgSrc);
        if (imgUrl == null) 
        {
            System.err.println("Couldn't find file: " + imgSrc);
        } 
        else 
        {
            try {
                img = ImageIO.read(imgUrl);
                g.drawImage(img, (int)x, (int)y - 10, null);
            } 
            catch (IOException ex) 
            {
                //ex.printStackTrace();
            }
        }
        
        // draw shield
        if (shieldHealth > 0)
        {
            imgUrl = getClass().getClassLoader().getResource(shieldImg);
            if (imgUrl == null) 
            {
                System.err.println("Couldn't find file: " + shieldImg);
            } 
            else 
            {
                try {
                    img = ImageIO.read(imgUrl);
                    g.drawImage(img, (int)x, (int)y-18, null);
                } 
                catch (IOException ex) 
                {
                    //ex.printStackTrace();
                }
            }
        }
    }
    
    public void drawPlayerIcon(double x, double y, Graphics2D g)
    {
        String imgSrc = playerImg;

        URL imgUrl = getClass().getClassLoader().getResource(imgSrc);
        if (imgUrl == null) 
        {
            System.err.println("Couldn't find file: " + imgSrc);
        } 
        else 
        {
            try {
                img = ImageIO.read(imgUrl);
                g.drawImage(img, (int)x, (int)y, null);
            } 
            catch (IOException ex) 
            {
                //ex.printStackTrace();
            }
        }
    }
    
    public void drawShieldIcon(double x, double y, Graphics2D g)
    {
        URL imgUrl = getClass().getClassLoader().getResource(shieldImg);
        if (imgUrl == null) 
        {
            System.err.println("Couldn't find file: " + shieldImg);
        } 
        else 
        {
            try {
                img = ImageIO.read(imgUrl);
                g.drawImage(img, (int)x, (int)y, null);
            } 
            catch (IOException ex) 
            {
                //ex.printStackTrace();
            }
        }
    }
}
