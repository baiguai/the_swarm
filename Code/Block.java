import java.awt.*;
import java.util.*;

public class Block
{
    // Properties
    private int centerX;
    private int centerY;
    private int blockHeight;
    private int blockWidth;
    
    public void setCenterX(int centerX)
    {
        this.centerX = centerX;
    }
    public void setCenterY(int centerY)
    {
        this.centerY = centerY;
    }
    
    // Constructor
    public Block(int centerX, int centerY, int blockHeight, int blockWidth)
    {
        this.centerX = centerX;
        this.centerY = centerY;
        this.blockHeight = blockHeight;
        this.blockWidth = blockWidth;
    }
    
    public void DrawBlock(Graphics2D g, Color color, int blockX, int blockY)
    {
        blockX++;
        blockY++;
        
        g.setColor(color);
        g.fillRect(centerX + (blockWidth * blockX) - blockWidth, centerY + (blockHeight * blockY) - blockHeight, blockWidth, blockHeight);
    }
    

    public void draw_A(Graphics2D g, Color c)
    {
        int x = 0;
        int y = 0;
        
        for (int i = 0; i < 3; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 17; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 1; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
            
            x += 5;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 3; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 17; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 6; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
            
            x += 5;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
    }
    
    public void draw_E(Graphics2D g, Color c)
    {
        int x = 0;
        int y = 0;
        
        for (int i = 0; i < 4; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 14; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 1; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 3; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 10; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 1; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 4; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 14; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
    }
    
    public void draw_H(Graphics2D g, Color c)
    {
        int x = 0;
        int y = 0;
        
        for (int i = 0; i < 4; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 5; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
            
            DrawBlock(g, c, x, y); x+=6;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 5; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 17; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 4; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 5; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
            
            DrawBlock(g, c, x, y); x+=6;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
    }

    public void draw_M(Graphics2D g, Color c)
    {
        int x = 0;
        int y = 0;
        
        for (int i = 0; i < 4; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 7; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
            
            DrawBlock(g, c, x, y); x+=2;
            
            for (int i2 = 0; i2 < 8; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 5; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 17; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 4; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 5; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
            
            DrawBlock(g, c, x, y); x+=2;
            
            for (int i2 = 0; i2 < 2; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
            
            DrawBlock(g, c, x, y); x+=2;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
    }
    
    public void draw_R(Graphics2D g, Color c)
    {
        int x = 0;
        int y = 0;
        
        for (int i = 0; i < 3; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 17; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 1; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
            
            x += 5;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 1; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 17; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 1; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 13; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 1; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 17; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 6; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
            
            x += 5;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
    }
    
    public void draw_S(Graphics2D g, Color c)
    {
        int x = 0;
        int y = 0;
        
        for (int i = 0; i < 4; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 14; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 1; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 3; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 14; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 1; i++)
        {
            x = 8;
            y++;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 4; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 14; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
    }
    
    public void draw_T(Graphics2D g, Color c)
    {
        int x = 0;
        int y = 0;
        
        for (int i = 0; i < 5; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 14; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 8; i++)
        {
            x = 4;
            y++;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
    }
    
    public void draw_W(Graphics2D g, Color c)
    {
        int x = 0;
        int y = 0;
        
        for (int i = 0; i < 4; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 5; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
            
            DrawBlock(g, c, x, y); x+=2;
            
            for (int i2 = 0; i2 < 2; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
            
            DrawBlock(g, c, x, y); x+=2;
            
            for (int i2 = 0; i2 < 6; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 5; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 17; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
        
        for (int i = 0; i < 4; i++)
        {
            x = 0;
            y++;
            
            for (int i2 = 0; i2 < 7; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
            
            DrawBlock(g, c, x, y); x+=2;
            
            for (int i2 = 0; i2 < 8; i2++)
            {
                DrawBlock(g, c, x, y); x+=1;
            }
        }
    }
}




























