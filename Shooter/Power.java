package Shooter;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;

public class Power extends GameObject {
	double speed = 0.2, dx = 0, dy = 0;
	boolean dead = false, act = false;
	Color col = Color.black;
	int type = 0, timer = 0, delay = 0;

	public Power(int xLoc, int yLoc, int type, double theta) {
		super(xLoc, yLoc, 10, 10);
		dx = speed * Math.cos(theta);
		dy = speed * Math.sin(theta);
		if (type == 1) {
			col = Color.orange; //bomb
		} else if (type == 2) {
			col = Color.magenta; //ray
		} else if (type == 3) {
			col = Color.white; //shield
		} else if (type == 4) {
			col = Color.red; // flamethrower
		} else if(type == 5) {
			col = Color.green; //ammo
		}else if(type == 6) {
			col = Color.blue;//extra life
			
		}
		this.type = type;

	}

	public void draw(Graphics2D win) {
		win.setColor(col);
		win.fill(this.getRectangle());

	}

	public void move(Ship s, ArrayList<BasicEnemy> be, Shooter game) {
		if (this.getRectangle().getX() - 1 < 0 || this.getRectangle().getX() + 10 > 1250) {
			dx = -dx;
			
		}
		if (this.getRectangle().getY() - 1 < 0 || this.getRectangle().getY() + 10 > 800){
			dy = -dy;
			
		}

		this.translate(dx, dy);
		if (act) {
			dx = 0;
			dy = 0;
			if (type == 1) {
				if (height < 300 && timer <= 3) {
					height += 6;
					width += 6;
					this.x -= 3;
					this.y -= 3;

				} else if (height >= 300 && timer <= 3) {

					delay++;

					if (delay == 50) {
						col = Color.red;
						timer++;
						
					} else if (delay == 100) {

						col = Color.yellow;
						delay = 0;
					}
				} if (timer > 3) {

					if (this.height > 0) {
						height -= 4;
						width -= 4;
						this.x += 2;
						this.y += 2;

					} else {
						dead = true;
					}
				}

			} else if (type == 2) {
				s.createRay = true;
				dead = true;

			} else if (type == 3) {
				s.shieldTimer = 400;
				s.s=true;
				game.saa=true;
				dead = true;

			} else if (type == 4) {
				s.blazePrep=true;
				s.blazeTimer = 220;
				dead = true;

			}else if (type == 5) {
				game.ammo = 100;
				game.saa=true;
				dead = true;
				
			}else if (type == 6) {
				
				s.health++;
				game.ph = true;
				dead = true;
				
				
			}
		}

	}

}
