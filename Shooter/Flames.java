package Shooter;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Random;

public class Flames extends GameObject{
	int timer = 0;
	boolean dead = false;
	FlameParticles[] parts = new FlameParticles [12];
	
	public Flames(double x, double y) {
		super(x, y, 10, 10);
		for (int i = 0; i < parts.length; i++) {
			
			parts[i] = new FlameParticles(this.x +Random(10), this.y+Random(6), Random(2));
			
		}
	}
	public void draw(Graphics2D win) {
for (int i = 0; i < parts.length; i++) {
			
			parts[i].move();
			parts[i].draw(win);
		}
		win.setColor(Color.RED);
		win.fill(this.getRectangle());
		if(timer >= 500) {
			dead = true;
		}
		
		
		timer++;
		
	}
	public double Random(int n) {
		Random ran = new Random();
		return ran.nextDouble()*n;
		
	}

}
