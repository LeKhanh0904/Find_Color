package minigame_mario;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class SimplePlatformer extends JPanel{
	public static JFrame frame;
	public static JPanel mainPanel;
	public static CardLayout cardLayout;
	public static GamePanel gamePanel;

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			frame = new JFrame("Simple Platformer");
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.setSize(900,600);
			frame.setResizable(false);
			
			cardLayout = new CardLayout();
			mainPanel = new JPanel(cardLayout);
			
			MenuPanel menuPanel = new MenuPanel();
			gamePanel = new GamePanel();
			SettingPanel settingPanel = new SettingPanel();
			
			mainPanel.add(menuPanel, "Menu");
			mainPanel.add(gamePanel, "Game");
			mainPanel.add(settingPanel, "Setting");
			
			frame.add(mainPanel);
			frame.setLocationRelativeTo(null);
			frame.setVisible(true);
			
			cardLayout.show(mainPanel, "Menu");
		});
    }
	
	public static void showGame() {
		cardLayout.show(mainPanel, "Game");
		gamePanel.requestFocusInWindow();
	}
}
