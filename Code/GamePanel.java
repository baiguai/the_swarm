import javax.swing.JPanel;
import java.awt.*;
import java.awt.image.*;
import java.awt.event.*;
import java.util.*;
import java.util.Properties;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.net.URL;
import java.net.URISyntaxException;

/*
    GAME PANEL CLASS
        This class is the 'central brain' of the game.
        It handles the updating and rendering of all the game elements.
*/
public class GamePanel extends JPanel implements Runnable, KeyListener
{
    // Enums
    public enum ScreenItems { Menu, GamePlay, Paused, GameOver };
    
    // Properties
    public static boolean isDev = false;
    private boolean newHigh = false;
    
    public static ScreenItems currentScreen = ScreenItems.Menu;
    public Menu screen_Menu = new Menu(WIDTH, HEIGHT);
    public static int WIDTH = 600;
    public static int HEIGHT = 600;
    private Thread thread;
    private boolean running;
    private BufferedImage image;
    private Graphics2D g;
    private int FPS = 30;
    private double averageFPS;
    
    public static Player player;
    public static ArrayList<Bullet> bullets;
    public static ArrayList<Enemy> enemies;
    public static ArrayList<Explosion> explosions;
    private Upgrade upgrade = new Upgrade(-1);
    private int upgradeThreshold = 500;
    private int startingPoints;
    private Stars stars;
    
    private long waveStartTimer;
    private long waveStartTimerDiff;
    public static int waveNumber;
    private boolean waveStart;
    private int waveDelay = 2000;
    
    private long oneUpStartTimer;
    private long oneUpStartTimerDiff;
    private int oneUpDelay = 2000;
    
    private Sound soundTrack = new Sound("Assets/Sounds/Darktheme.wav");
    private Sound menuSoundTrack = new Sound("Assets/Sounds/Menu.wav");
    private Sound menuClick = new Sound("Assets/Sounds/Click.wav");
    private Sound upgradeSound = new Sound("Assets/Sounds/Upgrade.wav");
    private ArrayList<Sound> explosionSounds = new ArrayList<Sound>();
    private int currentExplosionSound = 0;
    private int maxExplosionSounds = 4;
    private Sound hit = new Sound("Assets/Sounds/Hit.wav");
    private ArrayList<Sound> diveBombSounds = new ArrayList<Sound>();
    private int currentDiveBombSound = 0;
    private int maxDiveBombSounds = 4;
    
    public void setPaused(boolean paused)
    {
        if (currentScreen == ScreenItems.GameOver) return;
        
        if (paused)
        {
            currentScreen = ScreenItems.Paused;
            restartMenuSoundTrack();
        }
        else
        {
            currentScreen = ScreenItems.GamePlay;
            restartSoundTrack();
        }
    }
    
    
    // Constructor
    public GamePanel() 
    {
        super();
        
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setFocusable(true);
        requestFocus();
        
        //setProperty("HighScore", "200");
        //System.out.println(getHighScore()+"");

        for (int i = 0; i <= maxExplosionSounds; i++)
        {
            explosionSounds.add(new Sound("Assets/Sounds/Explode.wav"));
        }
        for (int i = 0; i <= maxDiveBombSounds; i++)
        {
            diveBombSounds.add(new Sound("Assets/Sounds/DiveBomb.wav"));
        }
    }
    
    // Core Methods
    public void run()
    {
        running = true;

        image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
        g = (Graphics2D) image.getGraphics();
        g.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(
            RenderingHints.KEY_TEXT_ANTIALIASING,
            RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        
        player = new Player();
        bullets = new ArrayList<Bullet>();
        enemies = new ArrayList<Enemy>();
        explosions = new ArrayList<Explosion>();
        stars = new Stars();
        
        waveStartTimer = 0;
        waveStartTimerDiff = 0;
        waveStart = true;
        waveNumber = 0;
        
        oneUpStartTimer = 0;
        oneUpStartTimerDiff = 0;
        
        long startTime;
        long URDTimeMillis;
        long waitTime;
        long totalTime = 0;
        int frameCount = 0;
        int maxFrameCount = 30;
        long targetTime = 1000 / FPS;
        
        currentScreen = ScreenItems.Menu;
        restartMenuSoundTrack();
        
        setHighScore();
        
        // Game Loop
        while (running) 
        {
            startTime = System.nanoTime();

            gameUpdate();
            gameDraw();
            gameRender();
            
            URDTimeMillis = (System.nanoTime() - startTime) / 1000000;
            waitTime = targetTime - URDTimeMillis;
            
            try
            {
                Thread.sleep(waitTime);
            }
            catch(Exception ex) { }
            
            totalTime += System.nanoTime() - startTime;
            frameCount++;
            
            if (frameCount == maxFrameCount)
            {
                averageFPS = 1000.0 / ((totalTime / frameCount) / 1000000);
                frameCount = 0;
                totalTime = 0;
            }
        }
    }
    
    private void gameUpdate() 
    {
        switch (currentScreen)
        {
            case Menu:
                // Starfield update
                stars.update();
                return;
                
            case GamePlay:
                // Starfield update
                stars.update();
                
                if (player.getOneUp()) oneUp();
                
                // New enemy wave
                if (waveStartTimer == 0 && enemies.size() == 0) 
                {
                    waveNumber ++;
                    waveStart = false;
                    waveStartTimer = System.nanoTime();
                }
                else 
                {
                    waveStartTimerDiff = (System.nanoTime() - waveStartTimer) / 1000000;
                    if (waveStartTimerDiff > waveDelay)
                    {
                        waveStart = true;
                        waveStartTimer = 0;
                        waveStartTimerDiff = 0;
                    }
                }
                
                // Create enemies
                if (waveStart && enemies.size() == 0)
                {
                    startingPoints = player.getScore();
                    createNewEnemies();
                }
                
                // One Up
                oneUpStartTimerDiff = (System.nanoTime() - oneUpStartTimer) / 1000000;
                if (oneUpStartTimerDiff > oneUpDelay)
                {
                    oneUpStartTimer = 0;
                    oneUpStartTimerDiff = 0;
                }
                
                // Player updates
                player.update();
                
                // Bullet updates
                for (int i = 0; i < bullets.size(); i++) 
                {
                    boolean remove = bullets.get(i).update();
                    if (remove && bullets.size() > 0) 
                    {
                        bullets.remove(i);
                        i--;
                    }
                }
                
                // Enemy updates
                for(int i=0; i < enemies.size(); i++) 
                {
                    enemies.get(i).update();
                }
                
                // Explosions
                for (int i = 0; i < explosions.size(); i++)
                {
                    boolean remove = explosions.get(i).update();
                    if (remove)
                    {
                        explosions.remove(i);
                        i--;
                    }
                }
                
                // Bullet / Enemy collision
                for (int i = 0; i < bullets.size(); i++)
                {
                    Bullet b =  bullets.get(i);
                    double bx = b.getX();
                    double by = b.getY();
                    double br = b.getR();
                    
                    for (int j = 0; j < enemies.size(); j++) 
                    {
                        Enemy e = enemies.get(j);
                        double ex = e.getX();
                        double ey = e.getY();
                        double er = e.getR();
                        
                        double dx = bx - ex;
                        double dy = by - ey;
                        double dist = Math.sqrt(dx * dx + dy * dy);
                        
                        if (dist < br + er && !e.isHit()) 
                        {
                            e.hit();
                            
                            if (e.getType() == 4 && e.isHit())
                            {
                                enemies.add(new Enemy(5, 1, e.getX()+e.getWidth(), e.getY()));
                                enemies.add(new Enemy(5, 1, e.getX()-e.getWidth(), e.getY()));
                                enemies.add(new Enemy(5, 1, e.getX(), e.getY()));
                            }
                            
                            explosions.add(new Explosion(e.getX(), e.getY(), e.getR(), (int)50));
        
                            explosionSounds.get(currentExplosionSound).playSound();
                            currentExplosionSound++;
                            if (currentExplosionSound >= maxExplosionSounds) currentExplosionSound = 0;
                            
                            if (e.getDiveBomb()) 
                            {
                                playDiveBombSound();
                            }
                            
                            player.addToScore(e.getPoints());
                            bullets.remove(i);
                            i--;
                            break;
                        }
                    }
                }
                
                // Check enemy position
                for (int i = 0; i < enemies.size(); i++)
                {
                    Enemy e = enemies.get(i);
                    
                    if (!e.isDead())
                    {
                        if (e.getY() == -e.getHeight() && e.getDiveBomb()) playDiveBombSound();
                        //if (e.getY() > HEIGHT - e.getHeight()) diveBombSound.stop();
                    }
                }
                
                // Check for dead enemies
                for (int i = 0; i < enemies.size(); i++)
                {
                    if (enemies.get(i).isDead())
                    {
                        //if (enemies.get(i).getDiveBomb()) diveBombSound.stop();
                        enemies.remove(i);
                        i--;
                    }
                }
                
                // Upgrade check
                if ((player.getScore() - startingPoints >= upgradeThreshold) &&
                    (waveNumber >= 3 && upgrade.getUpgradeType() == -1))
                {
                    upgrade.setUpgradeType(1);
                    startingPoints = player.getScore();
                }
                
                // Player / enemy collision
                if (!player.isRecovering())
                {
                    int px = (int)player.movement.getX();
                    int py = (int)player.movement.getY();
                    int pr = (int)player.movement.getHeight()/2;
                    for (int i = 0; i < enemies.size(); i++)
                    {
                        Enemy e = enemies.get(i);
                        double ex = e.getX();
                        double ey = e.getY();
                        double er = e.getR();
                        
                        double dx = px - ex;
                        double dy = py - ey;
                        double dist = Math.sqrt(dx * dx + dy * dy);
                        
                        if (dist < pr + er && !e.isHit()) 
                        {
                            e.hit();
                            
                            if (player.getShieldHealth() > 0)
                            {
                                player.hitShield();
                            }
                            else
                            {
                                player.loseLife();
                            }
        
                            hit.playSound();
                        }
                    }
                }
                
                // Player / upgrade collision
                if (!player.isRecovering() && upgrade != null)
                {
                    int px = (int)player.movement.getLeft();
                    int py = (int)player.movement.getTop();
                    int pr = (int)player.movement.getHeight()/2;
                    
                    int ux = upgrade.getX();
                    int uy = upgrade.getY();
                    int uWidth = upgrade.getWidth();
                    int uHeight = upgrade.getHeight();
                    
                    double dx = px - ux;
                    double dy = py - uy;
                    double dist = Math.sqrt(dx * dx + dy * dy);
                    
                    if (dist < pr + uHeight) 
                    {
                        if (upgrade.getUpgradeType() == 1) // shield
                        {
                            player.shieldHealth = 2;
                            upgrade.setUpgradeType(-1);
                            upgradeSound.playSound();
                        }
                    }
                }
                
                // Upgrade
                if (upgrade.getUpgradeType() != -1)
                {
                    upgrade.update();
                    if (upgrade.getY() > HEIGHT)
                    {
                        upgrade.setUpgradeType(-1);
                    }
                }
                
                // Check for game over
                if (player.getLives() <= 0)
                {
                    currentScreen = ScreenItems.GameOver;
                    setHighScore();
                    restartMenuSoundTrack();
                }
                break;
                
            case Paused:
                return;
                
            case GameOver:
                // Starfield update
                stars.update();
                
                waveStartTimer = 0;
                stopEnemiesSound();
                return;
        }
    }
 
    private void gameDraw() 
    {
        // Draw background
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);
        stars.draw(g);
        int x = 0;
        int y = 0;

        switch (currentScreen)
        {
            case Menu:
                screen_Menu.draw(g);
                return;
                
            case Paused:
            case GamePlay:
                if (currentScreen == ScreenItems.Paused)
                {
                    g.setFont(new Font("Century Gothic", Font.PLAIN, 18));
                    String s = "-  P A U S E D  -";
                    int length = (int)g.getFontMetrics().getStringBounds(s, g).getWidth();
                    g.setColor(new Color(255, 255, 255, 60));
                    g.drawString(s, WIDTH / 2 - length / 2, HEIGHT / 2);
                }
                
                // Draw player
                player.draw(g);
                
                // Draw upgrade
                if (upgrade != null)
                {
                    upgrade.draw(g);
                }
                
                // Draw player score
                g.setColor(Color.WHITE);
                g.setFont(new Font("Century Gothic", Font.PLAIN, 10));
                g.drawString("Score:  " + player.getScore(), WIDTH-100, 10);
                
                // Draw player lives
                for (int i = 0; i < player.getLives(); i++)
                {
                    player.drawPlayerIcon(10 + (20 * i), 15, g);
                }
                
                // Draw player bullets
                if (currentScreen == ScreenItems.GamePlay)
                {
                    int bCount = (player.getMaxBullets() - bullets.size());
                    g.setColor(Color.WHITE);
                    for (int i = 0; i < bCount; i++)
                    {
                        x = (20 * (player.getMaxLives()+1)) + (4 * i);
                        g.fillRect(x, 17, 2, 4);
                    }
                }
                
                // Draw shield health
                if (player.getShieldHealth() > 0)
                {
                    x = (20 * (player.getMaxLives()+1));
                    x += (player.getMaxBullets() * 2) + 35;
                    player.drawShieldIcon(x, 17, g);
                    x += (int)player.movement.getWidth() + 5;
                    g.setColor(Color.WHITE);
                    g.setFont(new Font("Century Gothic", Font.PLAIN, 10));
                    float shieldPerc = (player.getShieldHealth() * 100f) / player.getMaxShieldHealth();
                    g.drawString(":  " + (int)shieldPerc + "%", x, 20);
                }
                
                // Draw bullets
                for (int i = 0; i < bullets.size(); i++) 
                {
                    bullets.get(i).draw(g);
                }
                
                // Draw enemies
                for(int i=0; i < enemies.size(); i++) 
                {
                    enemies.get(i).draw(g);
                }
                
                // Draw explosions
                for (int i = 0; i < explosions.size(); i++)
                {
                    explosions.get(i).draw(g);
                }
                
                // Draw wave number
                if (waveStartTimer != 0 && currentScreen == ScreenItems.GamePlay) 
                {
                    g.setFont(new Font("Century Gothic", Font.PLAIN, 18));
                    String s = "-  L E V E L  " + waveNumber + "  -";
                    int length = (int)g.getFontMetrics().getStringBounds(s, g).getWidth();
                    int alpha = (int) (255 * Math.sin(3.14 * waveStartTimerDiff / waveDelay));
                    if (alpha < 0) alpha = 0;
                    if (alpha > 255) alpha = 255;
                    g.setColor(new Color(255, 255, 255, alpha));
                    g.drawString(s, WIDTH / 2 - length / 2, HEIGHT / 2);
                }
                
                // Draw one up
                if (oneUpStartTimer != 0) 
                {
                    g.setFont(new Font("Century Gothic", Font.PLAIN, 14));
                    String s = "-  O N E  U P  -";
                    int length = (int)g.getFontMetrics().getStringBounds(s, g).getWidth();
                    int alpha = (int) (128 * Math.sin(3.14 * oneUpStartTimerDiff / oneUpDelay));
                    if (alpha < 0) alpha = 0;
                    if (alpha > 255) alpha = 128;
                    g.setColor(new Color(255, 255, 255, alpha));
                    g.drawString(s, WIDTH / 2 - length / 2, HEIGHT / 2);
                }
                break;
                
            case GameOver:
                y = HEIGHT / 2 - 60;
                Image img;
                URL imgUrl = getClass().getClassLoader().getResource("Assets/Images/GameOver.png");
                if (imgUrl == null) 
                {
                    System.err.println("Couldn't find file: GameOver.png");
                } 
                else 
                {
                    try {
                        img = ImageIO.read(imgUrl);
                        g.drawImage(img, WIDTH / 2 - 188, y, null);
                    } 
                    catch (IOException ex) 
                    {
                        //ex.printStackTrace();
                    }
                }
                y += 79;
                
                g.setFont(new Font("Century Gothic", Font.PLAIN, 12));
                String s2 = "To restart press r";
                int length2 = (int)g.getFontMetrics().getStringBounds(s2, g).getWidth();
                g.setColor(new Color(255, 255, 255, 128));
                g.drawString(s2, WIDTH / 2 - length2 / 2, y);
                y += 20;
                
                s2 = "To view the menu press m";
                length2 = (int)g.getFontMetrics().getStringBounds(s2, g).getWidth();
                g.drawString(s2, WIDTH / 2 - length2 / 2, y);
                
                // get high score
                Properties prop = new Properties();
                OutputStream output = null;
                
                // Display score and high score
                g.setFont(new Font("Century Gothic", Font.PLAIN, 16));
                s2 = "Your Score:  " + player.getScore();
                if (newHigh)
                {
                    s2 += "  ! New High Score !";
                }
                g.drawString(s2, 40, 50);
                
                if (!newHigh)
                {
                    s2 = "High Score:  " + getHighScore();
                    g.drawString(s2, 40, 80);
                }
                break;
        }
    }
    
    private void gameRender()
    {
        Graphics g2 = this.getGraphics();
        g2.drawImage(image, 0, 0, null);
        g2.dispose();
    }
    
    
    // Methods    
    public void addNotify() 
    {
        super.addNotify();
        
        if (thread == null)
        {
            thread = new Thread(this);
            thread.start();
        }
        
        addKeyListener(this);
    }
    
    private void startOver()
    {
        waveNumber = 0;
        waveStartTimer = 0;
        enemies.clear();
        bullets.clear();
        player = new Player();
        restartSoundTrack();
        currentScreen = ScreenItems.GamePlay;
    }
    
    
    private void restartSoundTrack()
    {
        stopEnemiesSound();
        menuSoundTrack.stop();
        soundTrack.stop();
        soundTrack.setLoop(true);
        soundTrack.playSound();
    }
    private void restartMenuSoundTrack()
    {
        stopEnemiesSound();
        soundTrack.stop();
        menuSoundTrack.stop();
        menuSoundTrack.setLoop(true);
        menuSoundTrack.playSound();
    }
    private void playDiveBombSound()
    {
        diveBombSounds.get(currentDiveBombSound).playSound();
        currentDiveBombSound++;
        if (currentDiveBombSound > maxDiveBombSounds) currentDiveBombSound = 0;
    }
    private void stopEnemiesSound()
    {
        if (enemies == null || enemies.size() < 1) return;
        
        //diveBombSound.stop();
    }
    
    
    private void createNewEnemies()
    {
        enemies.clear();
        Enemy e;
        int modifier = waveNumber;
        
        if (modifier > 6) modifier = 6;
        
        for(int i = 0; i <= (6*waveNumber); i++) {
            if (i%3 == 0)
            {
                enemies.add(new Enemy(2, 1, Math.random() * GamePanel.WIDTH / 2 + GamePanel.WIDTH / 4, -5));
            }
            else if (i%4 == 0 && waveNumber > 3)
            {
                Random r = new Random();
                
                if (waveNumber > 5 && r.nextInt(3) >= 2)
                {
                    enemies.add(new Enemy(4, 1, Math.random() * GamePanel.WIDTH / 2 + GamePanel.WIDTH / 4, -5));
                }
                else
                {
                    enemies.add(new Enemy(3, 1, Math.random() * GamePanel.WIDTH / 2 + GamePanel.WIDTH / 4, -5));
                }
            }
            else if (i%4 == 0 && waveNumber > 5)
            {
                enemies.add(new Enemy(4, 1, Math.random() * GamePanel.WIDTH / 2 + GamePanel.WIDTH / 4, -5));
            }
            else
            {
                enemies.add(new Enemy(1, 1, Math.random() * GamePanel.WIDTH / 2 + GamePanel.WIDTH / 4, -5));
            }
        }
    }
    
    
    private void setHighScore()
    {
        int curHigh = getHighScore();
        newHigh = false;

        if (player.getScore() > curHigh)
        {
            setProperty("HighScore", player.getScore()+"");
            newHigh = true;
        }
    }
    private int getHighScore()
    {
        String s = getProperty("HighScore", "0");
        return Integer.parseInt(s);
    }
    
    private String getConfigPath()
    {
        try {
            File jarPath = new File(GamePanel.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            return new File(jarPath.getParentFile(), "swarm.config").getAbsolutePath();
        } catch (URISyntaxException e) {
            return "swarm.config";
        }
    }

    private void setProperty(String key, String value)
    {
        Properties prop = new Properties();
        OutputStream output = null;
        
        try {
            output = new FileOutputStream(getConfigPath());
    
            // set the properties value
            prop.setProperty(key, value);
    
            // save properties to project root folder
            prop.store(output, null);
    
        } catch (IOException io) {
            System.out.println("io error");
            io.printStackTrace();
        } finally {
            if (output != null) {
                try {
                    output.close();
                } catch (IOException e) {
                    System.out.println("finally error");
                    e.printStackTrace();
                }
            }
        }
    }
    private String getProperty(String key, String defaultValue)
    {
        Properties prop = new Properties();
        InputStream input = null;
        String val = "";

        try {
            input = new FileInputStream(getConfigPath());
            prop.load(input);
            val = prop.getProperty(key);
        } catch (IOException io) {
            System.out.println("io error");
            io.printStackTrace();
        } finally {
            if (input != null) {
                try {
                    input.close();
                } catch (IOException e) {
                    System.out.println("finally error");
                    e.printStackTrace();
                }
            }
        }

        if (val == null || val == "") val = defaultValue;

        return val;
    }
    
    
    
    private void oneUp()
    {
        oneUpStartTimer = System.nanoTime();
        player.setOneUp(false);
    }
    
    
    public void keyTyped(KeyEvent key) {}
    public void keyPressed(KeyEvent key)
    {
        int keyCode = key.getKeyCode();
        if (keyCode == KeyEvent.VK_LEFT) { player.movement.setMovingLeft(true); }
        if (keyCode == KeyEvent.VK_RIGHT) { player.movement.setMovingRight(true); }
        if (keyCode == KeyEvent.VK_UP) { player.movement.setMovingUp(true); }
        if (keyCode == KeyEvent.VK_DOWN) { player.movement.setMovingDown(true); }
        
        if (keyCode == KeyEvent.VK_Z) { player.setFiring(true); }
        
        if (keyCode == KeyEvent.VK_M)
        {
            if (currentScreen != ScreenItems.Menu)
            {
                menuClick.playSound();
                
                startOver();
                currentScreen = ScreenItems.Menu;
                soundTrack.stop();
                restartMenuSoundTrack();
            }
        }
        
        if (keyCode == KeyEvent.VK_R || keyCode == KeyEvent.VK_S)
        {
            menuClick.playSound();
            startOver();
        }
        
        if (keyCode == KeyEvent.VK_P)
        {
            if (currentScreen == ScreenItems.GamePlay ||
                currentScreen == ScreenItems.Paused)
            {
                menuClick.playSound();
                if (currentScreen == ScreenItems.Paused) 
                {
                    menuSoundTrack.stop();
                    restartSoundTrack();
                    currentScreen = ScreenItems.GamePlay; 
                }
                else 
                {
                    soundTrack.stop();
                    restartMenuSoundTrack();
                    currentScreen = ScreenItems.Paused; 
                }
            }
        }

        if (keyCode == KeyEvent.VK_Q)
        {
            System.exit(0);
        }
    }
    public void keyReleased(KeyEvent key) 
    {
        int keyCode = key.getKeyCode();
        if (keyCode == KeyEvent.VK_LEFT) { player.movement.setMovingLeft(false); }
        if (keyCode == KeyEvent.VK_RIGHT) { player.movement.setMovingRight(false); }
        if (keyCode == KeyEvent.VK_UP) { player.movement.setMovingUp(false); }
        if (keyCode == KeyEvent.VK_DOWN) { player.movement.setMovingDown(false); }
        
        if (keyCode == KeyEvent.VK_Z) { player.setFiring(false); }
    }
}

































