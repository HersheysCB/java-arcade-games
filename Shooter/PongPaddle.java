package Shooter;

import java.awt.Color;
import java.awt.Graphics2D;

public class PongPaddle extends GameObject {
	double dy;
	boolean left = false;

	public PongPaddle(int xLoc, boolean l) {
		super(xLoc, -275 / 2, 275, 30);
		left = l;
	}

	public void move(Shooter game) {

		if (game.gameStage == 7) {
			if (game.bossInitiate) {
				if (this.getRectangle().getCenterY() < 400) {
					dy = 1;
				} else {
					game.bossInitiate = false;
				}
			} else {
				if (left) {

					if (game.appL) {
						if (this.getRectangle().getCenterY() == game.ball.getRectangle().getCenterY()) {

							this.dy=game.ball.dy;
						} else {
							if (this.y + 275 / 2 < game.ball.y + 40) {
								this.dy = 2;
							} else {
								this.dy = -2;
							}
						}

					} else {
						dy = 0;
					}
				} else {
					if (game.appL) {
						dy = 0;
					} else {
						if (this.getRectangle().getCenterY() == game.ball.getRectangle().getCenterY()) {

							this.dy=game.ball.dy;
						} else {
							if (this.y + 275 / 2 < game.ball.y + 40) {
								this.dy = 2;
							} else {
								this.dy = -2;
							}
						}

					}
				}

			}
			this.translate(0, dy);
		}

	}

	public void draw(Graphics2D win) {
		win.setColor(Color.white);
		win.draw(this.getRectangle());
		win.setColor(Color.red);
		win.fill(this.getRectangle());

	}
}
