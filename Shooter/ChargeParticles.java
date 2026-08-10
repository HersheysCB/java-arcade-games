package Shooter;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Random;

public class ChargeParticles extends GameObject {
	int side = 0; // 1=l 2=u 3=r 4=d
	double change, move = 0, speed;

	public ChargeParticles(double x, double y, int side) {
		super(x, y, 3, 3);
		this.side = side;
		change = RandomD()*80;
		speed = RandomD()*4;

	}

	public void draw(Graphics2D win, boolean act, boolean vul) {
		if(act) {
		win.setColor(Color.magenta);
		win.fill(this.getRectangle());
		}else if(vul) {
			win.setColor(Color.gray);
			win.fill(this.getRectangle());
			}
		

	}

	public void move(PongBall p, boolean act, boolean vul) {
		if (act||vul) {
			if (side == 1) {
				this.x = p.x - move;
				this.y = p.y + change;
				if(this.x<p.x-10) {
					move=0;
				}

			} else if (side == 2) {
				this.x = p.x + change;
				this.y = p.y - move;
				if(this.y<p.y-10) {
					move=0;
				}

			} else if (side == 3) {
				this.x = p.x +80+ move;
				this.y = p.y + change;
				if(this.x>p.x+90) {
					move=0;
				}
			} else if (side == 4) {
				this.x = p.x  + change;
				this.y = p.y + 80 + move;
				if(this.y>p.y+90) {
					move=0;
				}
			}
			move+=speed;
			
		}

	}

	
	public double RandomD() {
		Random ran = new Random();
		return ran.nextDouble();

	}

}
