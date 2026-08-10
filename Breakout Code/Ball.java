package Breakout;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Random;

public class Ball extends Rectangle {
	Color col = new Color(255, 215, 0, 255) ;
	int speed = 3, dx = speed, dy = speed;
	
	public Ball() {
		
		super(400, 400, 10, 10);
		
		
		// new Rectangle(300, 300, 10, 10);
		
		
		
		
		
		
	}
	
	
	public void move(Paddle pad, int result, Boolean bomb, Breakout game) {
		
		
		if (this.intersects(pad)) {
			if(result == 1 ) {
			this.dy = - speed;
			if (this.dx > 0) {
				this.dx = (this.x-pad.x)/20+1;
			}
			if (this.dx < 0 || this.dx == 0) {
				this.dx = -((this.x-pad.x)/20+1);
			}
			
			}
			else {
				this.dx = -dx;
			}
			
		}
		
		if (this.getX() - 1 < 0 || this.getX() + 100 > 890) {
			dx = -dx;
			
		}
		if (this.getY() - 1 < 0 ) {
			dy = -dy;
			
		}
		if(this.getY() + 100 > 690) {
			game.lives--;
			this.setLocation(400, 400);
			pad.setLocation (400, 575);
			this.speed = 2;
		}
		if(game.brickCount == 0) {
			this.setLocation(400, 400);
		}
		
		this.translate(dx, dy);
		
		
		
		
		
	}
	
	
	public void draw(Graphics2D win, Boolean bomb) {
		if(bomb) {
			win.setColor(Color.black);
		}else {
		win.setColor(col);
		}
		win.fill(this);
		
		
		
	}
	
	
	
	
	
}
	