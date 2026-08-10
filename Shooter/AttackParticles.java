package Shooter;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Random;

public class AttackParticles extends GameObject{
	int side = 0; // 1=l 2=u 3=r 4=d
	double change, move = 0, speed;

	public AttackParticles(double x, double y, int side) {
		super(x, y, 4, 4);
		this.side = side;
		change = RandomD()*80;
		speed = RandomD()*50;

	}

	public void draw(Graphics2D win, boolean act) {
		if(act) {
		win.setColor(Color.red);
		win.fill(this.getRectangle());
		win.setColor(Color.green);
		win.draw(this.getRectangle());
		}

	}

	public void move(PongBall p, boolean act) {
		if (act) {
			if (side == 1) {
				this.x = p.x - move;
				this.y = p.y + change;
				if(this.x<0) {
					move=0;
				}

			} else if (side == 2) {
				this.x = p.x + change;
				this.y = p.y - move;
				if(this.y<0) {
					move=0;
				}

			} else if (side == 3) {
				this.x = p.x +80+ move;
				this.y = p.y + change;
				if(this.x>1250) {
					move=0;
				}
			} else if (side == 4) {
				this.x = p.x  + change;
				this.y = p.y + 80 + move;
				if(this.y>800) {
					move=0;
				}
			}
			move+=speed;
			speed+=0.002;
			
		}

	}

	
	public double RandomD() {
		Random ran = new Random();
		return ran.nextDouble();

	}

}
