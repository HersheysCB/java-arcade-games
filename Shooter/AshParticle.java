package Shooter;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Random;

public class AshParticle extends Rectangle {
	double dy;
	
	
	
	static int size= 2;
	
	int speed = 3, timer = 0;
	
	double gravity = 0;
	
	boolean first = true, live = true;
	
	Color col = Color.gray;
	
	//constructors
	public AshParticle() {
		
		super(0, 0, size, size);
		
		// random vectors
		
		
		timer = Random(60);
	}
	
	public void move(double x, double y, Ashes a) {
		if(first) {
		this.setLocation((int)x, (int) y);
		first = false;
		}
		
		if(timer <= 0) {
		this.translate(0, speed);
		}
		timer --;
		if(live && this.getCenterX()>800) {
			a.counter++;
			live = false;
			
		}
	}
	public int Random(int n) {
		Random ran = new Random();
		return ran.nextInt(n);
		
	}
	
	public void draw(Graphics2D win) {
		win.setColor(col);
		win.fill(this);
	}


}
