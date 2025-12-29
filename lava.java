import java.awt.*;
import javax.swing.*;

public class lava extends JPanel
 {
    public int lavaSizeX;
    public int lavaSizeY;
    public int lavaPositionX;
    public int lavaPositionY;
    public Color color;
    
    public lava(int x, int y, int sizeX, int sizeY)
    {
        this.lavaPositionX = x;
        this.lavaPositionY = y;
        this.lavaSizeX = sizeX;
        this.lavaSizeY = sizeY;
    }
}