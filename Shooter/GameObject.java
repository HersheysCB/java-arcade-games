package Shooter;

import java.awt.Rectangle;

public class GameObject {
	
	double x, y;
	
	double width , height;
	
	
	public GameObject(double x, double y, int height, int width) {
		
		this.width = width;
		this.height = height;
		this.x = x;
		this.y = y;
		
		
		
		
	}
	
	
	public void translate(double dx, double dy) {
		
		
		this.x += dx;
		this.y += dy;
		
		
		
	}
	
	public Rectangle getRectangle() {
		
		return new Rectangle((int)this.x, (int)this.y, (int)this.width, (int)this.height);
		
		
	}
	
	public boolean intersects(Rectangle r1) {
		
		return r1.intersects(this.getRectangle());
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
