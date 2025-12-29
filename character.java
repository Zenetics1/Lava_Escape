import java.awt.event.*;
import javax.swing.*;
public class character extends JPanel implements KeyListener
{
    GamePanel gamePanel = new GamePanel();
    public static lava lavaCollison = GamePanel.lava;

    public static void playerMovement(boolean moveLeft, boolean moveRight)
    {
        if(moveLeft == true) 
        {
           GamePanel.playerPositionX -= GamePanel.playerVelX;
        }
        if(GamePanel.playerPositionX < 0)
        {
            moveLeft = false;
            GamePanel.playerPositionX = 0;
        }
        if(moveRight == true)
        {
            GamePanel.playerPositionX += GamePanel.playerVelX;
        }
        if(GamePanel.playerPositionX > 1135)
        {
            moveRight = false;
            GamePanel.playerPositionX = 1135;
        }

        if(GamePanel.playerVelY <= 10)
        {
            GamePanel.playerVelY += GamePanel.acceleration;
        }
        GamePanel.playerPositionY += GamePanel.playerVelY;
        

        //System.out.println(GamePanel.playerVelY);

        if(GamePanel.playerPositionY > 811){
            GamePanel.playerPositionY = 811;
            GamePanel.acceleration = 0;
            GamePanel.playerVelY = 0;
        }

        for(plateform plateform : GamePanel.currentPlateformCourse)
        {
            if(GamePanel.playerPositionY + GamePanel.playerSizeY >= plateform.blockPositionY && GamePanel.playerPositionY + GamePanel.playerSizeY < plateform.blockPositionY + plateform.blockSizeY/2 && GamePanel.playerPositionX + GamePanel.playerSizeX > plateform.blockPositionX && GamePanel.playerPositionX < plateform.blockPositionX + plateform.blockSizeX)
            {
                GamePanel.playerPositionY = plateform.blockPositionY - GamePanel.playerSizeY;
                GamePanel.acceleration = 0;
                GamePanel.playerVelY = 0;
            }
            else
            {
                GamePanel.acceleration = 3;
            }

            if(GamePanel.playerPositionY <= plateform.blockPositionY + plateform.blockSizeY && GamePanel.playerPositionY > plateform.blockPositionY + plateform.blockSizeY/2 && GamePanel.playerPositionX + GamePanel.playerSizeX > plateform.blockPositionX && GamePanel.playerPositionX < plateform.blockPositionX + plateform.blockSizeX)
            {
                GamePanel.playerPositionY = plateform.blockPositionY + plateform.blockSizeY;
                GamePanel.playerVelY = 0;
            }

        }

        if(GamePanel.playerPositionY + GamePanel.playerSizeY >= lavaCollison.lavaPositionY)
        {
            GamePanel.endScreenFrame = true;
        }
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'keyPressed'");
    }
    @Override
    public void keyReleased(KeyEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'keyReleased'");
    }
    @Override
    public void keyTyped(KeyEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'keyTyped'");
    }
}