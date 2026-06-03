import java.awt.*;
import java.io.IOException;
import java.net.URL;
import javax.sound.sampled.*;
import javax.swing.*;
import java.util.*;

public class Sound
{
    Clip soundClip;
    AudioInputStream stream;
    
    private boolean loop = false;
    public void setLoop(boolean loop)
    {
        this.loop = loop;
    }
    
    // Constructor
    public Sound(String url) 
    {
        try
        {
            soundClip = AudioSystem.getClip();
            setSound(url);
        }
        catch (Exception e) { }
    }
    
    public void setSound(String url)
    {
        URL soundPath = getClass().getClassLoader().getResource(url);

        try 
        {
            stream = AudioSystem.getAudioInputStream(soundPath);
            soundClip.open(stream);
        } 
        catch (Exception e) 
        {
            System.err.println("setSound:  " + soundPath + "  :  " + e.getMessage());
            return;
        }
    }
    
    public synchronized void playSound() 
    {
        try
        {
            if (loop)
            {
                soundClip.loop(Clip.LOOP_CONTINUOUSLY);
            }

            soundClip.setFramePosition(0);
            soundClip.start();
        }
        catch (Exception e) { }
    }
    
    public synchronized void stop()
    {
        soundClip.stop();
        soundClip.flush();
        soundClip.setFramePosition(0);
    }
    public synchronized void start(boolean looped)
    {
        if (looped)
        {
            soundClip.loop(Clip.LOOP_CONTINUOUSLY);
        }
        
        soundClip.start();
    }
}
