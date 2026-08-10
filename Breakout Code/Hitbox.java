package Breakout;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Hitbox extends Rectangle{

public Hitbox(Ball ball) {
		
		super(300, 300, 100, 100 );
		
		
		// new Rectangle(300, 300, 10, 10);
		
		
	}
	public void move(Ball ball) {
		this.x=ball.x-50;
		this.y=ball.y-50;
	}
	public void draw (Graphics2D win, Breakout game) {
		if (game.bomb) {
			win.setColor(Color.red);
			win.draw(this);
		}
	}
	
}
