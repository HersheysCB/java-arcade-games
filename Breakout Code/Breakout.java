package Breakout;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

import Utilities.GDV5;
import Utilities.SoundDriverHo;

public class Breakout extends GDV5 {

	SoundDriverHo audio;
	BufferedImage bgImg;

	StringLeader lead = new StringLeader();

	Paddle pad = new Paddle(GDV5.KeysPressed);

	Ball b1 = new Ball();

	Hitbox hitbox = new Hitbox(b1);

	Boom boom = null;

	int row = 5;
	int cols = 10;
	int wordSpeed = 1;
	// counts
	int countdown = 60;
	int scoreCount = 0;
	int brickCount = 1;
	int ballCount = 20;
	int lives = 5;
	int screen = 1;
	int level =0;
	int revCount = 0;

	// powerup booleans
	int power = 5; // 0 is greenwave, 1 is padex, 2 is extra balls, 3 is bomb, 4 is extra life, 5
					// is default null

	boolean greenWave = false;
	boolean padEx = false;
	boolean play= false;

	boolean bomb = false;

	Brick[] wall = new Brick[row * cols];
	GreenBall[] wave = new GreenBall[cols];
	
	String[] sounds = new String[2];

	public Breakout() {
		String[] sounds = new String[2];
		sounds[0] = "jbr.wav";
		sounds[1] = "collision.wav";
		audio = new SoundDriverHo(sounds, this);
		
		
		

		bgImg = this.addImage("Santa For Breakout.jpg");
		
		for (int j = 0; j < cols; j++) {
			wave[j] = new GreenBall(j * Brick.width + Brick.width / 2);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Breakout b1 = new Breakout();
		b1.setBackground(Color.WHITE);
		b1.start();

	}
	public void levelConstructor() {
		revCount = 0;
		b1.setLocation(400, 400);
		if (level == 1) {
			lives = 5;
			row = 5;
			cols = 10;
			
			for (int i = 0; i < row; i++) {
				for (int j = 0; j < cols; j++) {
					wall[i * cols + j] = new Brick(j * (Brick.width + Brick.buffer), 2 * i * 18 + 50, 1);
				}

			}
			brickCount = row*cols;
		}
		if (level == 2) {
			lives = 5;
			row = 5;
			cols = 10;
			for (int i = 0; i < row; i++) {
				for (int j = 0; j < cols; j++) {
					wall[i * cols + j] = new Brick(j * (Brick.width + Brick.buffer), 2 * i * 18 + 50, 5 - i);
				}

			}
			brickCount = row*cols;
		}
		if (level == 3) {
			lives = 5;
			row = 5;
			cols = 10;
			for (int i = 0; i < row; i++) {
				for (int j = 0; j < cols; j++) {
					wall[i * cols + j] = new Brick(j * (Brick.width + Brick.buffer), 2 * i * 18 + 50, 3 + Math.abs(i-2));
				}

			}
			brickCount = row*cols;
		}
		if (level == 4) {
			row = 5;
			cols = 10;
			for (int i = 0; i < row; i++) {
				for (int j = 0; j < cols; j++) {
					wall[i * cols + j] = new Brick(j * (Brick.width + Brick.buffer), 2 * i * 18 + 50, 5);
				}

			}
			brickCount = row*cols;
		}
	}
	@Override
	public void update() {
		
		if (level == 5) {
			screen = -1;
		}
		audio.setVolume(0, -30);
		
		audio.setVolume(1, 6);
		if(!audio.isPlaying(0)) {
		audio.play(0);
		}
		if(play) {
			audio.play(1);
			play = false;
		}
		
		
		if (lives == 0) {
			screen = 0;
		}
		if (this.KeysPressed[KeyEvent.VK_ESCAPE]) {
			screen = 2;
			level = 1;
			levelConstructor();
		}
		if (this.KeysPressed[KeyEvent.VK_R]) {
			screen = 2;
			levelConstructor();
		}
		if(brickCount == 0) {
			level++;
			this.levelConstructor();
		}
		if (screen == 1) {
			wordSpeed = 1;
			if (this.KeysPressed[KeyEvent.VK_DOWN]) {
				wordSpeed = 12;
			}
			if (this.KeysPressed[KeyEvent.VK_UP]) {
				wordSpeed = -12;
			}
			if (this.KeysPressed[KeyEvent.VK_ENTER]) {
				screen++;
				level++;
				this.levelConstructor();
			}
			lead.move(this);
		}
		if (screen > 1) {
			revCount = 0;
			for(int i =0; i<wall.length; i++) {
				if (wall[i].dead) {
					revCount++;
				}
			}
			brickCount = 50-revCount;
			// TODO Auto-generated method stub
			countdown--;
			if (countdown == 0) {
				scoreCount--;
				countdown = 100;
			}
			pad.move(this);
			for (int i = 0; i < wall.length; i++) {
				wall[i].BP(this, b1, hitbox, wall, pad);
			}
			hitbox.move(b1);
			for (GreenBall green : wave) {
				green.move(wall, this);
			}
			greenWave = false;

			b1.move(pad, GDV5.collisionDirection(pad, b1, b1.dx, b1.dy), bomb, this);
			if (boom != null) {
				boom.update();
			}
			for (Brick b : wall) {

				b.Test(b1, boom, this, hitbox, wall);
			}
			if (Brick.boomTown) {
				boom = new Boom(b1);
				Brick.boomTown = false;
			}

			// powerup effects 0 is greenwave, 1 is padex, 2 is extra balls, 3 is bomb, 4 is
			// extra life, 5 is default null

			if (power == 0) {
				greenWave = true;
				power = 5;
			} else if (power == 1) {
				padEx = true;
				power = 5;
			} else if (power == 2) {
				lives--;
				power = 5;
			} else if (power == 3) {
				bomb = true;
				power = 5;
			} else if (power == 4) {
				lives++;
				power = 5;
			}
		}

	}

	@Override
	public void draw(Graphics2D win) {
		if (screen == -1) {
			Font go = new Font("Monospaced", Font.BOLD, 60);
			Font smal = new Font("Monospaced", Font.BOLD, 20);
			win.setFont(go);
			win.setColor(Color.red);
			win.drawString("You Won!!", 250, 200);
			win.setFont(smal);
			win.setColor(Color.red);
			win.drawString("Your score is" + Integer.toString(scoreCount), 288, 280);
			
		}
		if (screen == 1) {
			Font exp = new Font("Monospaced", Font.BOLD, 18);
			win.setFont(exp);
			win.setColor(Color.red);
			win.drawString("(press down to make words go zoooooommm)", lead.x, lead.y);
			win.drawString("Excited to give the children their Christmas presents, Santa got ", lead.x, lead.y + 25);
			win.drawString("in his sleigh and began his world tour. After a couple countries,", lead.x,
					lead.y + 25 * 2);
			win.drawString("he began giving presents in Mexico. When he got to El Chapo's house,", lead.x,
					lead.y + 25 * 3);
			win.drawString("he dropped by a lump of Coal. El Chapo saw this and was furious.", lead.x, lead.y + 25 * 4);
			win.drawString("As Santa started to fly away, El Chapo ordered his gunman to fire", lead.x,
					lead.y + 25 * 5);
			win.drawString("at the Jolly St. Nick. Santa was hit bad and fell down to the ground", lead.x,
					lead.y + 25 * 6);
			win.drawString("Immediately, he called you (the weird ass kid from The Polar Express", lead.x,
					lead.y + 25 * 7);
			win.drawString("and one of the few people who knows Santa) to help him get all his", lead.x,
					lead.y + 25 * 8);
			win.drawString("things and continue to give the presents. Unfortunately, Trump's wall", lead.x,
					lead.y + 25 * 9);
			win.drawString("is in between you and all of Santa's things. Luckily, you are a pro", lead.x,
					lead.y + 25 * 10);
			win.drawString("racketball player like the loser you are. Use the left and right keys", lead.x,
					lead.y + 25 * 11);
			win.drawString("to move your racket ball and break through the wall. ", lead.x, lead.y + 25 * 12);
			win.drawString("Be careful though! Some of the brick are just Border Patrol officers", lead.x,
					lead.y + 25 * 13);
			win.drawString("in disguise and they shoot bullets!!(they are dressed in blue).", lead.x, lead.y + 25 * 14);
			win.drawString("Also some bricks will give different power ups that the liberals left", lead.x,
					lead.y + 25 * 15);
			win.drawString("for any Mexicans that wanted to RacketBall their way into America. I", lead.x,
					lead.y + 25 * 16);
			win.drawString("could tell you what they each did, but that's no fun.", lead.x, lead.y + 25 * 17);
			win.drawString("Now go save Christmas!!", lead.x, lead.y + 25 * 18);
			win.drawString("-Harshin Shah", lead.x, lead.y + 25 * 19);
			win.drawString("(Press enter to start)", lead.x, lead.y + 25 * 20);

		}
		if (screen == 0) {
			Font go = new Font("Monospaced", Font.BOLD, 60);
			Font smal = new Font("Monospaced", Font.BOLD, 20);
			win.setFont(go);
			win.setColor(Color.red);
			win.drawString("GAME OVER", 250, 200);
			win.setFont(smal);
			win.setColor(Color.red);
			win.drawString("Press 'r' to restart", 288, 280);
		}

		// win.drawImage(bgImg, null, 0, 0);

		if (screen > 1) {
			
			Font exp = new Font("Monospaced", Font.BOLD, 20);
			hitbox.draw(win, this);
			pad.drawPaddle(win);
			if (boom != null) {
				boom.draw(win);
			}
			b1.draw(win, bomb);
			for (GreenBall green : wave) {
				green.draw(win);
			}

			for (Brick b : wall) {
				b.draw(win, pad, this);
			}

			win.setColor(Color.BLACK);
			win.setFont(exp);
			win.drawString("Score:" + Integer.toString(scoreCount), 10, 30);
			win.drawString("Lives:" + Integer.toString(lives), 700, 30);
			win.drawString("Level:" + Integer.toString(level), 350, 30);
			

		}
	}

}
