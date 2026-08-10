package Shooter;

import java.awt.Color;
import java.awt.Graphics2D;

public class FlameParticles extends GameObject {
	double sx,sy, s;
	public FlameParticles(double xloc,double yloc, double speed) {
		super(xloc,yloc,2,2);
		sx = xloc;
		sy = yloc;
		s = speed;
	}
	public void move() {
		this.translate(0, -s);
		if(this.sy-this.y>15) {
			this.y = sy;
		}
		
	}
	public void draw(Graphics2D win) {
		win.setColor(Color.orange);
		win.fill(this.getRectangle());
	}

}
