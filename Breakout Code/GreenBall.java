package Breakout;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Random;

public class GreenBall extends Rectangle{
	Color col = Color.green;
	
	public GreenBall(int xLoc) {
		
		super(xLoc, -500, 10, 10);
	}
	public void move(Brick[] wall, Breakout game) {
		this.translate(0, -3);
		for (Brick b : wall) {
			if(this.intersects(b)&&b.health>0) {
				game.brickCount--;
				this.y =-500;
				if (b.health ==1) {
					b.health = -5;
					
				}else {
				b.health--;
				
				}
			}
		}
		if (game.greenWave&&Random(2)==1) {
			this.y = 600;
			
		}
		
	}
	public int Random(int n) {
		Random ran = new Random();
		return ran.nextInt(n);
		
	}
	public void draw (Graphics2D win) {
		win.setColor(col);
		win.fill(this);
	}

}
