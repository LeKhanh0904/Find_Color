package minigame_mario;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel implements ActionListener{
	enum GameState{
		PLAYING,
		PAUSE
	}
	
	Timer timer; // Set time cho game -> lặp lại theo chu kỳ
    int playerX = 100, playerY = 300;
    int playerWidth = 40, playerHeight = 40;
    int velX = 0, velY = 0; // Tạo độ ngang, dọc sẽ được cộng vào khi nhấn nút
    boolean onGround = false; // Như tên :)

    // Gravity và nền đất
    final int GRAVITY = 1; //Trọng lực
    final int FLOOR_Y = 415;

    // Chướng ngại vật
    List<List<Rectangle>> maps = new ArrayList<>();
    int currentMapIndex = 0;
    List<Rectangle> obstacles;
    boolean onObs = false;
    
    // Bẫy, sát thương, thanh máu
    int health = 3;
    List<List<Rectangle>> traps = new ArrayList<>();
    List<Rectangle> trap;
    
    GameState gameState = GameState.PLAYING;
    Rectangle btnContinue = new Rectangle(250, 200, 300, 80);
    Rectangle btnHome = new Rectangle(250, 300, 300, 80);
    
    public void loadMaps() {
    	List<Rectangle> map1 = new ArrayList<Rectangle>();
    	map1.add(new Rectangle(300, FLOOR_Y - 40, 50, 40));
    	map1.add(new Rectangle(500, FLOOR_Y - 40, 50, 40));
    	map1.add(new Rectangle(700, FLOOR_Y - 40, 50, 40));
    	map1.add(new Rectangle(500, FLOOR_Y - 80, 50, 40));
    	map1.add(new Rectangle(550, FLOOR_Y - 40, 50, 40));
    	map1.add(new Rectangle(450, FLOOR_Y - 40, 50, 40));
    	
    	List<Rectangle> map2 = new ArrayList<Rectangle>();
    	map2.add(new Rectangle(500, FLOOR_Y - 40, 50, 40));
    	map2.add(new Rectangle(500, FLOOR_Y - 80, 50, 40));
    	map2.add(new Rectangle(550, FLOOR_Y - 40, 50, 40));
    	map2.add(new Rectangle(450, FLOOR_Y - 40, 50, 40));
    	map2.add(new Rectangle(500, FLOOR_Y - 120, 50, 40));
    	
    	
    	
    	maps.add(map1);
    	maps.add(map2);
    	
    	// Cập nhật bẫy
    	traps.clear();
    	
    	List<Rectangle> trap1 = new ArrayList<Rectangle>();
    	trap1.add(new Rectangle(200, FLOOR_Y - 20, 40, 20));
    	
    	List<Rectangle> trap2 = new ArrayList<Rectangle>();
    	trap2.add(new Rectangle(350, FLOOR_Y - 20, 40, 20));
    	trap2.add(new Rectangle(400, FLOOR_Y - 20, 40, 20));
    	
    	traps.add(trap1);
    	traps.add(trap2);

    	
    }
    
    @Override
    public void addNotify() {
    	super.addNotify();
    	requestFocusInWindow();
    }
    
    public GamePanel() {
    	loadMaps();
    	obstacles = maps.get(currentMapIndex);
    	trap = traps.get(currentMapIndex);
    	
    	setBackground(Color.CYAN);
        
        setFocusable(true);
        requestFocusInWindow();
        
        addKeyListener(new KeyAdapter() {
        	@Override
        	public void keyPressed(KeyEvent e) {
        		int code = e.getKeyCode();

                if (code == KeyEvent.VK_LEFT) velX = -5; // Đi trái
                if (code == KeyEvent.VK_RIGHT) velX = 5; // Đi phải
                if (code == KeyEvent.VK_UP && onGround) {
                	velY = -20; // Nhảy
                }
                if (code == KeyEvent.VK_SPACE) {
                	if (gameState == GameState.PLAYING) {
                		gameState = GameState.PAUSE;
                	} else if (gameState == GameState.PAUSE) {
                		gameState = GameState.PLAYING;
                	}
                }
        	}
        	
        	@Override
        	public void keyReleased(KeyEvent e) {
        		int code = e.getKeyCode();
                if (code == KeyEvent.VK_LEFT || code == KeyEvent.VK_RIGHT) velX = 0;
        	}
        });
        
        addMouseListener(new MouseAdapter() {
        	@Override
        	public void mousePressed(MouseEvent e) {
        		if (gameState == GameState.PAUSE) {
        			if (btnHome.contains(e.getPoint())) {
        				gameState = GameState.PLAYING;
        				SimplePlatformer.cardLayout.show(SimplePlatformer.mainPanel, "Menu");
        			} else if (btnContinue.contains(e.getPoint())) {
        				gameState = GameState.PLAYING;
        			}
        		}
        	}
        });
        
        timer = new Timer(15, this);
        timer.start();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
    	if(gameState == GameState.PLAYING) {
    		updateGame();
    	}
    	repaint(); // Khá quan trọng, tác dụng vẽ lại liên tục khi kết hợp với timer
    	
    }
    
    private void updateGame() {
    	// Trọng lực
        velY += GRAVITY; // khi nhấn nút nhảy, velY giảm xuống = -20, lúc này liên tục tăng velY +1 làm như đang rớt xuống
        
        // Kiểm tra va chạm và di chuyển
        Rectangle playerRectX = new Rectangle(playerX + velX, playerY, playerWidth, playerHeight);
        Rectangle playerRectY = new Rectangle(playerX, playerY + velY, playerWidth, playerHeight);
        
        for(Rectangle obs : obstacles) {
        	if(playerRectX.intersects(obs)) {
        		if(velX > 0) {
        			playerX = obs.x - playerWidth;
        		} else if(velX < 0) {
        			playerX = obs.x + obs.width;
        		}
        		velX = 0;
        	}
        }
        
        playerX += velX; //Di chuyển ngang
        
        for(Rectangle obs : obstacles) {
        	if(playerRectY.intersects(obs)) {
        		if(velY > 0) {
        			playerY = obs.y - playerHeight;
        			onGround = true;
        		} else if(velY < 0) {
        			playerY = obs.y + obs.height;
        		}
        		velY = 0;
        	}
        }
        
        playerY += velY; // Di chuyển dọc

        Rectangle feet = new Rectangle(playerX, playerY + 1, playerWidth, playerHeight);
        //Kiểm tra chạm bẫy
        for (Rectangle t : trap) {
        	if(feet.intersects(t)) {
        		health--;
        		if(health <= 0) {
        			health = 3;
        			returnMapPrimary();
        		}
        		
        		// Quay về đầu map
        		playerX = 1;
        		playerY = FLOOR_Y - playerHeight;
        		velX = velY = 0;
        		break;
        	}
        }
        
        // Kiểm tra chạm đất
        for(Rectangle obs : obstacles) {
        	if(feet.intersects(obs)) {
        		onObs = true;
        		break;
        	}
        }
        
        if (playerY + playerHeight >= FLOOR_Y) {
            playerY = FLOOR_Y - playerHeight;
            velY = 0;
            onGround = true;
        } else if(onObs){
            onGround = true;
            onObs = false;
        } else {
        	onGround = false;
        }
        
        if (playerX + playerWidth >= getWidth()) {
        	nextMapFromRight();
        } else if (playerX <= 0) {
        	returnMapFromLeft();
        }
    }
    
    private void nextMapFromRight() {
    	currentMapIndex = (currentMapIndex + 1) % maps.size();
    	obstacles = maps.get(currentMapIndex);
    	trap = traps.get(currentMapIndex);
    	playerX = 1;
    }
    
    private void returnMapFromLeft() {
    	currentMapIndex = (currentMapIndex - 1 + maps.size()) % maps.size();
    	obstacles = maps.get(currentMapIndex);
    	trap = traps.get(currentMapIndex);
    	playerX = getWidth() - playerWidth - 1;
    }
    
    private void returnMapPrimary() {
    	currentMapIndex = 0;
    	obstacles = maps.get(currentMapIndex);
    	trap = traps.get(currentMapIndex);
    	playerX = 1;
    }
    
    @Override
    protected void paintComponent(Graphics g) {
    	super.paintComponent(g);
    	
    	if (gameState == GameState.PLAYING) {
    		drawGame(g);
    	} else if (gameState == GameState.PAUSE) {
    		drawPause(g);
    	}
    }
    
    private void drawGame(Graphics g) {
        // Vẽ nền đất
        g.setColor(Color.GREEN);
        g.fillRect(0, FLOOR_Y, getWidth(), getHeight() - FLOOR_Y);

        // Vẽ nhân vật
        g.setColor(Color.RED);
        g.fillRect(playerX, playerY, playerWidth, playerHeight);
        
        // Vẽ chướng ngại vật
        g.setColor(Color.DARK_GRAY);
        for(Rectangle obs : obstacles) {
        	g.fillRect(obs.x, obs.y, obs.width, obs.height);
        }
        
        // Vẽ tên map
        g.setColor(Color.BLACK);
        g.drawString("Map " + (currentMapIndex + 1), getWidth() - 50, 20);
        
        //Vẽ thanh máu
        g.setColor(Color.RED);
        for(int i = 0; i < health; i++) {
        	g.fillRect(i*35+10, 10, 30, 30);
        }
        
        //Vẽ bẫy
        g.setColor(Color.MAGENTA);
        for(Rectangle t : trap) {
        	int spikeWidth = t.width / 3; // Số gai = 3
        	int spikeHeight = t.height;
        	
        	for (int i = 0; i < 3; i++) {
        		int spikeX = t.x + i * spikeWidth;
        		
        		int[] xPoints = {spikeX, spikeX + spikeWidth/2, spikeX + spikeWidth};
        		int[] yPoints = {t.y + spikeHeight, t.y, t.y + spikeHeight}; // t.y ở giữa - Độ nhọn
        		
        		g.fillPolygon(xPoints, yPoints, 3);
        	}
        }
        
    }
    
    private void drawPause(Graphics g) {
    	g.setColor(new Color(0, 0, 0, 150));
    	g.fillRect(0, 0, getWidth(), getHeight());
    	
    	g.setColor(Color.WHITE);
    	g.fillRoundRect(200, 150, 400, 300, 30, 30);
    	
    	g.setColor(Color.BLACK);
    	g.fillRoundRect(200, 150, 400, 300, 30, 30);
    	
    	g.setColor(Color.LIGHT_GRAY);
    	g.fillRect(btnContinue.x, btnContinue.y, btnContinue.width, btnContinue.height);
    	g.setColor(Color.BLACK);
    	g.drawString("Continue", 360, 250);
    	
    	g.setColor(Color.LIGHT_GRAY);
    	g.fillRect(btnHome.x, btnHome.y, btnHome.width, btnHome.height);
    	g.setColor(Color.BLACK);
    	g.drawString("Home", 360, 350);
    }
    
//    @Override
//	public void mousePressed(MouseEvent e) {
//		if (gameState == GameState.MENU) {
//			if (btnStart.contains(e.getPoint())) {
//				gameState = GameState.PLAYING;
//				playerX = 1;
//				playerY = FLOOR_Y;
//				health = 3;
//				currentMapIndex = 0;
//			}
//			if (btnSettings.contains(e.getPoint())) {
//				gameState = GameState.SETTINGs;
//			}
//		} else if (gameState == GameState.SETTINGs) {
//			gameState = GameState.MENU;
//		} else if (gameState == GameState.PAUSE) {
//			if (btnContinue.contains(e.getPoint())) {
//				gameState = GameState.PLAYING;
//			}
//			if (btnHome.contains(e.getPoint())) {
//				gameState = GameState.MENU;
//			}
//		}
//		
//	}
}
