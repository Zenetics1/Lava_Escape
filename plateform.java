import java.awt.*;
import javax.swing.*;

public class plateform extends JPanel
 {
    public int movePlateforms = 1;

    public int blockSizeX;
    public int blockSizeY;
    public int blockPositionX;
    public int blockPositionY;
    public Color color;
    
    public plateform(int x, int y, int sizeX, int sizeY)
    {
        this.blockPositionX = x;
        this.blockPositionY = y;
        this.blockSizeX = sizeX;
        this.blockSizeY = sizeY;
    }
}
