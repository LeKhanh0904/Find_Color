package minigame_mario;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JPanel;

public class SettingPanel extends JPanel{
	
	public SettingPanel() {
		setBackground(Color.DARK_GRAY);
		
		addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				if (e.getPoint() != null) {
					SimplePlatformer.cardLayout.show(SimplePlatformer.mainPanel, "Menu");
				}
			}
		});
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		g.setFont(new Font("Arial", Font.BOLD, 36));
		g.drawString("Nothing in here :3", 220, 300);
	}
}
