package Shooter;


import java.awt.Graphics2D;
import java.util.Random;

import Shooter.AshParticle;

public class Ashes {
	AshParticle[] parts = new AshParticle [100];
	int x, y;
	boolean on = true;
	int counter = 0;

	public Ashes(){
		for (int i = 0; i < parts.length; i++) {
			
			parts[i] = new AshParticle();
			
		}
	}
		
		
	
	public void update(double x, double y ) {
		
	
		for (AshParticle p : parts) {
			
			p.move(x+Random(20), y+Random(20), this);
		}
		
	}
	public double Random(int n) {
		Random ran = new Random();
		return ran.nextInt(n);
		
	}
	public void draw(Graphics2D win) {
		for (AshParticle p : parts) {
			p.draw(win);
			
			
		}
		
	}

}
