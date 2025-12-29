import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class StartScreen extends JPanel implements ActionListener
 {
    public static GamePanel gamePanel = new GamePanel();

    JFrame startFrame;
    JButton startButton;
    JLabel gameTitle;
    JLabel creatorCredit;
    JTextField enterPlayerName;

    public StartScreen()
    {
        startFrame = new JFrame();
        startButton = new JButton("Start");
        gameTitle = new JLabel("Lava Escape!");
        creatorCredit = new JLabel("By: William Kim");
        enterPlayerName = new JTextField("Enter Username");

        gameTitle.setBounds(330, 200, 1000, 100);
        gameTitle.setFont(new Font("SansSerif", Font.PLAIN, 90));
        startFrame.add(gameTitle);

        creatorCredit.setBounds(500, 300, 1000, 100);
        creatorCredit.setFont(new Font("SansSerif", Font.PLAIN, 30));
        startFrame.add(creatorCredit);

        enterPlayerName.setBounds(450, 500, 300, 100);
        enterPlayerName.setFont(new Font("SansSerif", Font.PLAIN, 30));
        startFrame.add(enterPlayerName);
        enterPlayerName.addActionListener(this);

        startButton.setBounds(400, 700, 400, 100);
        startButton.setFocusable(false);
        startButton.setFont(new Font("SansSerif", Font.BOLD, 50));
        startFrame.add(startButton);
        startButton.addActionListener(this);

        startFrame.setSize(1200, 900);
        startFrame.getContentPane().setBackground(Color.red);
        startFrame.setResizable(false);
        startFrame.setLayout(null);
        startFrame.setVisible(false);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource() == startButton)
        {
          GamePanel.startScreenFrame = false;
        }
    }

}
