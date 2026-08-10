package Shooter;

import java.awt.Graphics2D;
import java.util.Random;

public class ChargeUp {
	ChargeParticles[] parts = new ChargeParticles[70];
	AttackParticles[]aparts=new AttackParticles[15000];
	int side = 0;
	boolean act = false, att = false, vul = false;

	public ChargeUp(int s, PongBall p) {
		side = s;
		for (int i = 0; i<parts.length; i++) {
			parts[i]= new ChargeParticles(Random(80), p.y, side);
		}
		for (int i = 0; i<parts.length; i++) {
			aparts[i]= new AttackParticles(Random(80), p.y, side);
		}
		
		

	}
	public void update(PongBall p) {
		
		for (int i = 0; i<parts.length; i++) {
			parts[i].move(p, act, vul);
		}
		

		for (int i = 0; i<parts.length; i++) {
			aparts[i].move(p, att);
		}
		
		
	}
	public void draw(Graphics2D win) {
		for (int i = 0; i<parts.length; i++) {
			parts[i].draw(win, act, vul);
		}
		for (int i = 0; i<parts.length; i++) {
			aparts[i].draw(win, att);
		}
	}
	public double Random(int n) {
		Random ran = new Random();
		return ran.nextInt(n);

	}

}
