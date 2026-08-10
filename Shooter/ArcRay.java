package Shooter;

import java.awt.Color;
import java.awt.Graphics2D;

public class ArcRay extends GameObject {
	
	int timer = 200;
	double theta;
	boolean getTheta = true;
	
	
	
	public ArcRay() {
		super(0,0,2,2);
		
	}
	public void move(Ship s) {
		if(timer>0) {
			this.x=s.hitBox.getCenterX()+ 20*Math.sin(s.theta)-this.height/2;
			this.y=s.hitBox.getCenterY()- 20*Math.cos(s.theta)-this.width/2;
			timer --;
			this.height+=.8;
			this.width+=.8;
		}else {
			if(getTheta) {
				theta = s.theta;
				getTheta = false;
			}else {
				this.translate((Math.sin(theta)*8), -(Math.cos(theta)*8));
				
			}
		}
		
		
		
	}
	public void draw(Graphics2D win){
		win.setColor(Color.magenta);
		win.fill(this.getRectangle());
		win.setColor(Color.red);
		win.draw(getRectangle());
		
		
		
	}
	
}
