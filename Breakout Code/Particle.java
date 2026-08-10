package Breakout;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Random;

public class Particle extends Rectangle{
	//fields
	double dx, dy;
	
	int range = 5;
	
	static int size= 4;
	
	static double gravity = .3;
	
	Color col = Color.pink;
	
	//constructors
	public Particle(Ball ball) {
		
		super(ball.x, ball.y, size, size);
		
		// random vectors
		Random rand = new Random();
		
		dx = range * rand.nextGaussian();
		dy = range * rand.nextGaussian();
		
		
	}
	
	public void move() {
		dy += gravity;
		this.translate((int)dx, (int)dy);
	}
	public void draw(Graphics2D win) {
		win.setColor(col);
		win.fill(this);
	}

}
