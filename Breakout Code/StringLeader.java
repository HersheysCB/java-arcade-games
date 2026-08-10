package Breakout;

import java.awt.Rectangle;

public class StringLeader extends Rectangle {
	public StringLeader() {
		super(10, 590, 5, 5);
	}
	public void move(Breakout game) {
		
		this.translate(0, -game.wordSpeed/2);
		
		}
		
	}

