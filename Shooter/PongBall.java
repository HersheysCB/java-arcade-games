package Shooter;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Random;

public class PongBall extends GameObject {
	
	double dy, dx = 0, speedx = 1, speedy =1;
	
	ChargeUp[] charges = new ChargeUp[4];
	
	int attackSide = 0, attackTimer = 0, health =80;
	Rectangle healthBar = new Rectangle (0,0,80,10);
	Rectangle healthBarBorder = new Rectangle (0,0,80,10);
	
	public PongBall() {
		super(1250/2 - 40, -40 ,80,80);
		for(int i = 0; i<4; i++) {
			charges[i] = new ChargeUp(i+1, this);
		}
	}
	public void move(Shooter game) {
		if(game.gameStage == 7) {
			healthBar.x=(int)this.x;
			healthBar.y=(int)this.y+100;
			healthBarBorder.x=(int)this.x;
			healthBarBorder.y=(int)this.y+100;
			if(game.bossInitiate) {
				if (this.getRectangle().getCenterY()<400){
					dy = 1;
				}else {
					game.bossInitiate = false;
					dy =1.5;
					dx = 1.5;
				}
			}else {
				
				
				if (this.getRectangle().intersects(game.padL.getRectangle())||this.getRectangle().intersects(game.padR.getRectangle())) {
					dx = -dx;
					if(game.appL) {
						game.appL = false;
					}else {
						game.appL = true;
					}
					
				}
				if (this.getRectangle().getY() - 1 < 0 || this.getRectangle().getY() + 82 >= 800) {
					dy = -dy;
					
				}
				for(Bullets b: game.bullet) {
					if(this.getRectangle().intersects(b.getRectangle())) {
						b.dead = true;
					}
				if(charges[attackSide].vul) {
					for(ChargeParticles p: charges[attackSide].parts) {
						
							if(p.getRectangle().intersects(b.getRectangle())) {
								
								health--;
								game.score+=5;
								healthBar.width=health;
								b.dead=true;
								
							}
						}
					}
					
					
				}
				
				attack();
				
			}
			this.translate(dx , dy);	
			if(health == 0) {
				
				game.gameStage = 8;
			}
			
		}
		
		
		
		
		
		
		
		
	}
	
	public void attack() {
		if (attackTimer ==1) {
			attackSide = Random(4);
			charges[attackSide].act=true;
			
		}else if(attackTimer ==60*4) {
			charges[attackSide].att=true;
			charges[attackSide].act=false;
			
		}else if(attackTimer == 60*18) {
			charges[attackSide].vul=true;
			charges[attackSide].att=false;
			
			
		}else if(attackTimer ==60*26) {
			charges[attackSide].vul=false;
			attackTimer = 0;
			
			
		}
		
		charges[attackSide].update(this);
		
		
		attackTimer++;
		
	}
	
	
	public int Random(int n) {
		Random ran = new Random();
		return ran.nextInt(n);
		
	}
	public void draw(Graphics2D win) {
		win.setColor(Color.white);
		win.draw(this.getRectangle());
		win.draw(healthBarBorder);
		win.setColor(Color.red);
		win.fill(this.getRectangle());
		win.setColor(Color.green);
		win.fill(healthBar);
		
		
		if(attackTimer>0) {
		charges[attackSide].draw(win);
		}
		
		
	}
}
