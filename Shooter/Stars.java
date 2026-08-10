package Shooter;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Random;

public class Stars extends Rectangle {
	
	

	
	int speed;
	
	
	
	
	
	
	
	Color col = Color.white;
	
	//constructors
	public Stars(int size) {
		super(20, 900, size, size);
		
		
		speed = 4-size;
		
		
		// random vectors
		
		
		
	}
	
	public void move() {
		Random ran = new Random();
		this.translate(0, speed);
		if (this.y > 800 ) {
			this.x = (int) (ran.nextGaussian() * 800);
			this.y = (int) (ran.nextGaussian() * 400 - 900);
		}
		
	}
	
	
	public void draw(Graphics2D win) {
		win.setColor(col);
		win.fill(this);
		
	}

}
