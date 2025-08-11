package minigame_mario;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JPanel;

public class MenuPanel extends JPanel{
	Rectangle btnStart = new Rectangle(300, 200, 200, 50);
    Rectangle btnSettings = new Rectangle(300, 270, 200, 50);
    Rectangle btnExit = new Rectangle(300, 340, 200, 50);
    
    public MenuPanel() {
    	setBackground(Color.WHITE);
    	
    	addMouseListener(new MouseAdapter() {
    		@Override
    		public void mousePressed(MouseEvent e) {
    			if (btnStart.contains(e.getPoint())) {
    				SimplePlatformer.showGame();
    			} else if (btnSettings.contains(e.getPoint())) {
    				SimplePlatformer.cardLayout.show(SimplePlatformer.mainPanel, "Setting");
    			} else if (btnExit.contains(e.getPoint())) {
    				System.exit(0);
    			}
    		}
    	});
    }
    
    @Override
    protected void paintComponent(Graphics g) {
    	super.paintComponent(g);
    	g.setFont(new Font("Arial", Font.BOLD, 36));
    	g.drawString("MENU", 280, 150);
    	
    	g.setFont(new Font("Arial", Font.PLAIN, 24));
    	g.drawRect(btnStart.x, btnStart.y, btnStart.width, btnStart.height);
    	g.drawString("Start!!!", btnStart.x + 50, btnStart.y + 35);
    	
    	g.drawRect(btnSettings.x, btnSettings.y, btnSettings.width, btnSettings.height);
    	g.drawString("Setting", btnSettings.x + 10, btnSettings.y + 35);
    	
    	g.drawRect(btnExit.x, btnExit.y, btnExit.width, btnExit.height);
    	g.drawString("Exit", btnExit.x + 50, btnExit.y + 35);
    }
}
