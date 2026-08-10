package Breakout;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Random;

public class PowerUps extends Rectangle {
	Color col;
	int dec;
	
	int speed = 20;
	
	public PowerUps(Brick b1) {
		super((int)b1.getCenterX(), (int)b1.getCenterY(), 6, 6);
		dec = Random(5);
		if (dec == 0) {
			col = Color.green;
		} else if (dec == 1) {
			col = Color.blue;
		} else if (dec == 2) {
			col = Color.orange;
		} else if (dec == 3) {
			col = Color.black;
		} else if (dec == 4) {
			col = Color.pink;
		} 
		
	}
	public void move() {
		
		this.translate(0, 1);
	}
	public int Random(int n) {
		Random ran = new Random();
		return ran.nextInt(n);
		
	}
	public void test(Paddle pad, Breakout game) {
		if (this.intersects(pad)) {
			col = Color.white;
			this.setLocation(900, 900);
			game.power = dec;
		}
	}
	public void draw(Graphics2D win) {
		win.setColor(col);
		win.fill(this);
	}

}
