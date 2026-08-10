package Breakout;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;

public class Paddle extends Rectangle {
	//fields
	Color col = Color.green;
	
	int dx = 0, speed = 5, counter = 0;
	//constructors
	
	boolean [] keys;
	
	
	
	
	public Paddle(boolean [] keys) {
		super(400, 575, 100, 10);
		
		this.keys = keys;
	}
	
	
	//methods
	
	public void move(Breakout game) {
		if(game.padEx) {
			counter++;
			this.width = 180;
			if(counter > 1000) {
				this.width = 100;
				counter = 0;
				game.padEx = false;
			}
		}
		dx = 0;
		if (keys[KeyEvent.VK_RIGHT]) {
			dx = speed;
			if (this.getX() + this.width + dx > 800) {
				dx = 0;

			}
		}
		if (keys[KeyEvent.VK_LEFT]) {
			dx = -speed;
			if (this.getX() + dx < 0) {
				dx = 0;

			}
		}
		translate (dx, 0);
		
		
	}
	
	
	
	
	
	public void drawPaddle(Graphics2D win) {
		if(this.width>120) {
			win.setColor(Color.blue);
		}else {
		win.setColor(col);
		}
		win.fill(this);
		win.setColor(Color.black);
		win.draw(this);
		win.setColor(col);
	}
}
