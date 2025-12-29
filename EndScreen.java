import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class EndScreen extends JPanel implements ActionListener
 {
    public static StartScreen startScreen = new StartScreen();

    JFrame exitFrame;
    JButton exitButton;
    JButton restartButton;
    JLabel endMessage;

    public EndScreen()
    {
        exitFrame = new JFrame();
        exitButton = new JButton("Exit");
        restartButton = new JButton("Restart");
        endMessage = new JLabel("Game over!");

        endMessage.setBounds(360, 200, 500, 100);
        endMessage.setFont(new Font("SansSerif", Font.PLAIN, 90));
        exitFrame.add(endMessage);

        exitButton.setBounds(400, 400, 400, 100);
        exitButton.setFocusable(false);
        exitButton.setFont(new Font("SansSerif", Font.BOLD, 50));
        exitFrame.add(exitButton);
        exitButton.addActionListener(this);

        restartButton.setBounds(400, 600, 400, 100);
        restartButton.setFocusable(false);
        restartButton.setFont(new Font("SansSerif", Font.BOLD, 50));
        exitFrame.add(restartButton);
        restartButton.addActionListener(this);


        exitFrame.setSize(1200, 900);
        exitFrame.getContentPane().setBackground(Color.red);
        exitFrame.setResizable(false);
        exitFrame.setLayout(null);
        exitFrame.setVisible(false);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == exitButton)
        {
            exitFrame.dispose();
        }
        if(e.getSource() == restartButton)
        {
            exitFrame.setVisible(false);
            startScreen.startFrame.setVisible(true);
            GamePanel.startScreenFrame = true;
            GamePanel.frameRate = true;
            GamePanel.endScreenFrame = false;
        }
    }
}
