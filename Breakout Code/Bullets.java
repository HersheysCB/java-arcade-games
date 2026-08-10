package Breakout;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Bullets extends Rectangle{
	public Bullets(Brick brick){
		super((int)brick.getCenterX(),(int)brick.getCenterY(), 5, 5 );
	}
	public void Move(Brick brick, Paddle pad, Breakout game) {
		if (brick.health == -1|| brick.health == -2) {
			if (this.intersects(pad)) {
				game.lives--;
				this.setLocation(900, 900);
			}
			if(brick.counter==250) {
				this.setLocation((int)brick.getCenterX(),(int)brick.getCenterY()+5);
				brick.counter = 0;
			}else {
				this.translate(0, 4);
			}
		}
		
	}
	public void draw(Graphics2D win, Brick brick) {
		
			win.setColor(Color.red);
			win.fill(this);
		
	}
}
