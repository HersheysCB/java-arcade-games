package Breakout;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Random;

import Utilities.GDV5;

public class Brick extends Rectangle {
	
	

	// instance fields
	Color currentColor = new Color(0, 0, 0, 110);
	int health = 5, dest = 50, counter = 0;
	boolean powered = false;
	PowerUps power = new PowerUps(this);
	boolean borderP = false;
	Bullets bullet = new Bullets(this);
	boolean dead = false;

	// static fields

	static int width = 79, height = 30, buffer = 2;
	static boolean boomTown = false;
	
	

	// constructor
	public Brick(int x, int y, int lives) {

		// rectangle r1 = new Rectangle (0, 0, 100,100)
		super(x, y, width, height);

		health = lives;
		
		if (this.Random(2) == 1) {
			powered = true;
			
		}
		if (this.Random(10)==1) {
			borderP = true;
		}

	}
	public int Random(int n) {
		Random ran = new Random();
		return ran.nextInt(n);
		
	}

	public void Test(Ball ball, Boom boom, Breakout game, Hitbox hitbox, Brick[] wall) {
		// health --;
		
		if (health > 0) {
			
			if (this.intersects(ball)) {
				health--;
				game.play = true;
				if(game.bomb) {
					for(int i =0; i < wall.length; i++ ) {
						if(hitbox.intersects(wall[i])) {
							wall[i].health--;
						}
					}
					game.bomb=false;
				}
				

				game.scoreCount+= 10;

				if (GDV5.collisionDirection(this, ball, ball.dx, ball.dy) % 2 != 0) {
					ball.dy *= -1;
				} else {
					ball.dx *= -1;
				}
				

			}
			
			
			
			
			
		}
		if (health == 0) {
			boomTown = true;
			game.brickCount--;
			if(borderP) {
				health --;
			}else {
				health =-5;
			}
			
		}
		if (health <= 0) {
			dead = true;
		}

	}
	public void BP(Breakout game, Ball ball, Hitbox hitbox, Brick[] wall, Paddle pad) {
		if (health == -1) {
			bullet.Move(this, pad, game);
			if (this.y<350) {
				this.translate(0, 1);
				
			}else {
				health --;
			}
		}
		if(health == -2) {

			if (this.intersects(ball)) {
				health--;
				if(game.bomb) {
					for(int i =0; i < wall.length; i++ ) {
						if(hitbox.intersects(wall[i])) {
							wall[i].health--;
						}
					}
					game.bomb=false;
				}
				

				game.scoreCount += 10;

				if (GDV5.collisionDirection(this, ball, ball.dx, ball.dy) % 2 != 0) {
					ball.dy *= -1;
				} else {
					ball.dx *= -1;
				}
				

			}
			bullet.Move(this, pad, game);
			counter++;
			
				
				if(this.x == dest) {
					dest = Random(650);
					
				}
				else{
					if(this.x>dest) {
						this.translate(-1, 0);
					}
					if(this.x<dest) {
						this.translate(1, 0);
					}
				}
			
			
		}
	}

	public void draw(Graphics2D win, Paddle pad, Breakout game) {
		
		if (health > 0) {
			currentColor = new Color(255, 0, 0, (health * 40));
			win.setColor(currentColor);
			win.fill(this);
			win.setColor(Color.black);
			win.draw(this);
		}
		if (health < 0) {
			
			if (powered) {
				power.draw(win);
			}
			if (powered) {
				power.move();
			}
			
			
		}
		if(health == -1||health == -2) {
			win.setColor(Color.blue);
			win.fill(this);
			win.setColor(Color.black);
			win.draw(this);
			bullet.draw(win, this);
		}
		power.test(pad, game);
		
	}
}
