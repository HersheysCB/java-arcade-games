package Shooter;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Bullets extends GameObject {
	int speed;
	double theta;
	boolean dead = false;
	
	
	
	
	
	Color col = Color.green;
	
	//constructors
	public Bullets(int x, int y, double ptheta) {
		super((x + 20*Math.sin(ptheta)) ,( y - 20*Math.cos(ptheta)), 3, 3);
		
		
		speed = 4;
		
		theta = ptheta;
		
		// random vectors
		
		
		
	}
	public boolean isDead() {
		return dead;
	}
	
	public void move() {
		this.translate((Math.sin(theta)*7), -(Math.cos(theta)*7));
		//this.translate(10, 10);
	}
	
	
	public void draw(Graphics2D win) {
		win.setColor(col);
		win.fill(this.getRectangle());
		
	}

}


