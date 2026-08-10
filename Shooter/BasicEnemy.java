package Shooter;

import java.awt.Color;
import java.awt.Graphics2D;

public class BasicEnemy extends GameObject {
	double speed = 1;
	boolean dead = false;
	Ashes ash = new Ashes();
	double dx, dy, t = 0;
	boolean dying = false, pcheck = false, act = false;
	int timer = 0, para = 0, pcount = 0;

	Color col = Color.red;
	Color col2 = Color.white;

	public BasicEnemy(int xLoc, int yLoc) {
		super(10, 10, 1, 1);
		this.x = xLoc;
		this.y = yLoc;

	}

	public boolean isDead() {
		return dead;
	}

	public void death() {
		dying = true;
		
		act = false;

	}

	public void move(Ship ship, Shooter game) {
		/*
		 * if (ship.hitBox.getX()>this.x) { this.dx=1; } if (ship.hitBox.getX()<this.x)
		 * { this.dx=-1; } if (ship.hitBox.getY()<this.y) { this.dy=-1; } if
		 * (ship.hitBox.getY()>this.y) { this.dy=1; }
		 */
		if (game.gameStage == 3) {
			double xDiff = this.x - ship.hitBox.getX(), yDiff = this.y - ship.hitBox.getY();

			double theta = -Math.atan2(yDiff, xDiff);

			if (this.height < 18) {
				this.height += .2;
				this.width += .2;
			}else if(!dying) {
				act=true;
			}

			this.translate(dx, dy);

			this.dx = (speed * -Math.cos(theta));
			this.dy = (speed * Math.sin(theta));

		} else if (game.gameStage == 5) {
			act=true;

			this.height = 18;
			this.width = 18;

			col = Color.blue;

			if (para == 0) {

				x = (600 * Math.sin(3 * t + Math.PI / 2)) + 1250 / 2;
				y = (600 * Math.sin(t));
				if (this.y < 0 && pcheck) {

					t = 0;

					
					pcheck=false;
					para++;
					

				} else if (this.y > 0) {
					pcheck = true;
				}

			} else if (para == 1) {
				x = (500 * Math.sin(4 * t + Math.PI / 3)) + 1250 / 2;
				y = (1200 * Math.sin(t));
				if (this.y < 0 && pcheck) {

					t = 0;

					game.basicTimer++;
					para++;
					pcheck=false;

				} else if (this.y > 0) {
					pcheck = true;
				}
			} else if(para==2) {
				x = (600 * Math.cos(4 * t + Math.PI / 3)) + 1250 / 2;
				y = (400 * Math.sin(t));
				if (this.y < 0 && pcheck) {

					t = 0;

					game.basicTimer++;
					para++;
					pcheck=false;

				} else if (this.y > 0) {
					pcheck = true;
				}
			}
				
			
			else if (para == 3) {

				x = (Math.asin(2*Math.PI*t)+Math.sin(t));
				y = (Math.cos(5*Math.PI*t)-Math.sin(t*6));
				
				if (this.y < 0 && pcheck) {

					t = 0;

					game.basicTimer++;
					para++;
					pcheck=false;

				} else if (this.y > 0) {
					pcheck = true;
				}
			} else if (para == 4) {

				x = (300 * Math.sin(3 * t + Math.PI / 2)) + 1250 / 2;
				y = (500 * Math.sin(t));
				if (this.y < 0 && pcheck) {

					t = 0;

					game.basicTimer++;
					para++;
					pcheck=false;

				} else if (this.y > 0) {
					pcheck = true;
				}

			} else if (para == 5) {

				x = (600 * Math.sin(7 * t + Math.PI / 3)) + 1250 / 2;
				y = (600 * Math.sin(t));
				if (this.y < 0 && pcheck) {

					t = 0;

					game.basicTimer++;
					para++;
					pcheck=false;

				} else if (this.y > 0) {
					pcheck = true;
				}
			} else if (para == 6) {

				x = (100 * Math.sin(3 * t + Math.PI / 2)) + 1250 / 2;
				y = (800 * Math.sin(t*4));
				if (this.y < 0 && pcheck) {

					t = 0;

					game.basicTimer++;
					para++;
					pcheck=false;

				} else if (this.y > 0) {
					pcheck = true;
				}
			} else if (para == 7) {

				x = (600 * Math.sin(5 * t + Math.PI )) + 1250 / 2;
				y = (600 * Math.sin(t/Math.PI));
				if (this.y < 0 && pcheck) {

					t = 0;

					game.basicTimer++;
					para++;
					pcheck=false;

				} else if (this.y > 0) {
					pcheck = true;
				}
			} else if (para == 8) {

				x = (600 * Math.sin(3 * t + Math.PI / 2)) + 1250 / 2;
				y = (600 * Math.sin(t));
				if (this.y < 0 && pcheck) {

					t = 0;

					game.basicTimer++;
					para++;
					pcheck=false;

				} else if (this.y > 0) {
					pcheck = true;
				}
			}
			t += 0.016;

		}

	}

	public void draw(Graphics2D win, Shooter game) {
		if (!dying) {
			win.setColor(col);
			win.fill(this.getRectangle());

			win.setColor(col2);

			win.draw(this.getRectangle());
		}
		if (dying) {
			
			speed = 0;

			ash.update(this.getRectangle().getX(), this.getRectangle().getY());
			ash.draw(win);

			if (timer > 300) {
				if (!dead) {
					game.kills++;
				}
				dead = true;

			}
			timer++;

		}

	}

}
