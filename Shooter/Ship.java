package Shooter;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Polygon;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.event.KeyEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

public class Ship extends Polygon {
	// fields

	// constructors
	int speed = 7, dx = 0, dy = 0, shieldTimer = 0, blazeTimer = 0, health = 5;

	double theta = 0, freeTheta = 0;

	boolean[] keys;

	Arc2D.Double thrusterL;
	Arc2D.Double thrusterR;
	Arc2D.Double shield;
	Polygon rocketR = new Polygon();
	Polygon rocketL = new Polygon();
	Rectangle2D hitBox = new Rectangle();
	Rectangle hurtBox = new Rectangle();
	ArrayList<ArcRay> rays = new ArrayList<ArcRay>();
	ArrayList<Flames> blazeTrail = new ArrayList<Flames>();

	boolean s = false, createRay = false, blazePrep = false, blaze = false, inv = false;

	public Ship(boolean[] keys) {
		int scale = 5;

		int[] xValues = { 2, 2, 3, 4, 6, 8, 9, 10, 10, 8, 8, 7, 7, 5, 5, 4, 4, 2 };
		int[] yValues = { 10, 4, 3, 4, 2, 4, 3, 4, 10, 10, 8, 8, 9, 9, 8, 8, 10, 10 };

		for (int i = 0; i < xValues.length; i++) {

			this.addPoint(scale * xValues[i], scale * yValues[i]);

		}

		hitBox = this.getBounds2D();
		hurtBox = this.getBounds();
		hurtBox.height += 28;
		hurtBox.width += 28;
		hurtBox.x -= 14;
		hurtBox.y -= 14;

		int[] rockLx = { 3, 4, 2 };
		int[] rockLy = { 3, 4, 4 };

		for (int i = 0; i < rockLx.length; i++) {

			rocketL.addPoint(scale * rockLx[i], scale * rockLy[i]);

		}

		thrusterL = new Arc2D.Double(Arc2D.PIE);
		thrusterR = new Arc2D.Double(Arc2D.PIE);
		shield = new Arc2D.Double(Arc2D.OPEN);

		this.keys = keys;

		thrusterL.x = scale * 2;
		thrusterL.y = scale * 10 - 5;
		thrusterL.height = scale * 2;
		thrusterL.width = scale * 2;
		thrusterL.extent = -180;

		thrusterR.x = scale * 8;
		thrusterR.y = scale * 10 - 5;
		thrusterR.height = scale * 2;
		thrusterR.width = scale * 2;
		thrusterR.extent = -180;

		shield.x = hitBox.getX() - 14;
		shield.y = hitBox.getY() - 14;
		shield.height = hitBox.getHeight() + 28;
		shield.width = hitBox.getWidth() + 28;
		shield.extent = 360;

	}

	public void draw(Graphics2D win, ArrayList<BasicEnemy> basicEnemies) {
		for (ArcRay s : rays) {
			s.draw(win);
			s.move(this);
			for (BasicEnemy e : basicEnemies) {
				if (e.intersects(s.getRectangle())) {
					e.death();
				}
			}
		}
		for (Flames f : blazeTrail) {
			f.draw(win);
			for(BasicEnemy b: basicEnemies) {
			if(f.getRectangle().intersects(b.getRectangle())) {
				b.death();
			}
			}
		}
		AffineTransform at = new AffineTransform();

		Shape hb = at.createTransformedShape(hitBox);

		at.rotate(theta, (hb.getBounds()).getCenterX(), (hb.getBounds()).getCenterY());

		Shape shape = at.createTransformedShape(this);
		Shape shape1 = at.createTransformedShape(thrusterL);
		Shape shape2 = at.createTransformedShape(thrusterR);
		hb = at.createTransformedShape(hitBox);

		// win.draw(hitBox);
		if (blazePrep) {
			win.setColor(Color.ORANGE);
		} else if (blaze) {
			win.setColor(Color.RED);
		} else {
			win.setColor(Color.white);
		}
		win.fill(shape);
		if (s) {
			win.draw(shield);
		}
		// win.setColor(Color.red);
		// win.draw(hurtBox);

		win.setColor(Color.black);
		if (keys[KeyEvent.VK_UP]) {
			win.setColor(Color.CYAN);

		}
		if (keys[KeyEvent.VK_UP]) {

			win.fill(shape1);
			win.fill(shape2);
		}

		theta = theta % (2 * Math.PI);
		
		
	}

	public void move(Shooter game) {
		if(game.gameStage == 0) {
			dx=6;
			dy = 4;
			if(this.hitBox.getCenterX()>=1250/2) {
				game.gameStage =1;
			}
			
		}else if (game.gameStage == 3||game.gameStage ==5||game.gameStage ==7 && !game.bossInitiate) {

			if (createRay) {
				rays.add(new ArcRay());
				createRay = false;
			}
			if (shieldTimer <= 0) {
				s = false;

			} else {
				shieldTimer--;
			}
			if (blazePrep) {
				dy = 0;
				dx = 0;
				blazeTimer--;
				if (blazeTimer == 0) {
					blaze = true;
					blazeTimer = 100;
					blazePrep = false;
				}

			} else if (blaze) {
				blazeTrail.add(new Flames(hitBox.getCenterX(), hitBox.getCenterY()));
				dy = -(int) (Math.cos(theta) * 10);
				dx = (int) (Math.sin(theta) * 10);
				blazeTimer--;
				if (blazeTimer == 0) {
					blaze = false;
				}

			} else if (keys[KeyEvent.VK_UP]) {

				dy = -(int) (Math.cos(theta) * speed);
				dx = (int) (Math.sin(theta) * speed);
				freeTheta = theta;
			}

			if (keys[KeyEvent.VK_RIGHT]) {
				theta += 0.06;

			}
			if (keys[KeyEvent.VK_LEFT]) {
				theta -= 0.06;

			}
			if (hitBox.getY() - (int) (Math.cos(theta) * 7) < 0) {
				dy = 0;

			} else if (hitBox.getY() - (int) (Math.cos(theta) * 7) > 760) {
				dy = 0;
			}

			if (hitBox.getX() + (int) (Math.sin(theta) * 7) < 0) {
				dx = 0;
			} else if (hitBox.getX() + (int) (Math.sin(theta) * 7) > 1210) {
				dx = 0;
			}
		}else if(game.gameStage!=1) {
			
			if(this.hitBox.getCenterX()<1250/2) {
				dx = 1;
			}
			if(this.hitBox.getCenterX()>1250/2) {
				dx = -1;
			}
			if(this.hitBox.getCenterY()<800/2+160) {
				dy = 1;
			}
			if(this.hitBox.getCenterY()>800/2+160) {
				dy = -1;
			}
			shieldTimer=0;
		}

		this.translate(dx, dy);
		rocketL.translate(dx, dy);
		hurtBox.translate(dx, dy);
		hitBox.setRect(getBounds2D());

		thrusterL.x += dx;
		thrusterL.y += dy;
		thrusterR.x += dx;
		thrusterR.y += dy;
		shield.x += dx;
		shield.y += dy;
		blazeTrail.removeIf(p -> p.dead);

		if (shieldTimer > 100) {

		}

		// dx = (int) (Math.sin(freeTheta)*4);

		// dy = -(int)(Math.cos(freeTheta)*4);

		dx = 0;
		dy = 0;

	}
}
