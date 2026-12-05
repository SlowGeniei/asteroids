package asteroids;

import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class ComputePlayer extends ComputeEntity {
	
	/*
	  Remember that velocity and movement is a per-tick basis.
	  30tps with vel of 10 means 300px/sec.
	  
	  Current TPS == 60
	  */
	
	final double WEIGHT = 25;
	final double COLLISION_RADIUS = 10;
	
	//final double max_vx = 10;
	//final double max_vy = 10;
	final double vStepSize = 0.05;
	final double maxVel = 7;

	final double maxHealth = 100;
	double health = maxHealth;
	
	public ComputePlayer (int pos_x, int pos_y, ListEditor listEditor) {
		dx = 0;
		dy = 0;
		
		setPos_x(pos_x);
		setPos_y(pos_y);
		
		super.setListEditor(listEditor);
		
		GraphicsEntity gp = new GraphicsPlayer();
		this.setGe(gp);
		gp.setCe(this);
		
		listEditor.scheduleComputeAdd(this);
		listEditor.scheduleGraphicsAdd(gp);
		
		this.setWeight(WEIGHT);
		this.setCollisionRadius(COLLISION_RADIUS);
	}
	
	@Override
	public void tick(KeyboardInterface ki, MouseInterface mi, int panelSize_x, int panelSize_y) {
		
		//x/y pull from super class
		double x = getPx();
		double y = getPy();
		
		//Player Input checks
		if (ki.isPressed(KeyEvent.VK_W)) {dy -= vStepSize;}
		if (ki.isPressed(KeyEvent.VK_A)) {dx -= vStepSize;}
		if (ki.isPressed(KeyEvent.VK_S)) {dy += vStepSize;}
		if (ki.isPressed(KeyEvent.VK_D)) {dx += vStepSize;}
		
		//Euclidian velocity decay
		if (dx*dx + dy*dy > maxVel*maxVel) {//sqrt-less vel check (for efficiencies' sake, but maybe not efficient)
			double vec = Math.sqrt(dx*dx + dy*dy);
			dx *= maxVel / vec;
			dy *= maxVel / vec;
		}
		
		//Ball wraps
		if ((x + dx) <= 0) {x = panelSize_x;
		} else if ((x + dx) >= panelSize_x) {x = 0;
		} else {x += dx;}
		
		if ((y + dy) <= 0) {y = panelSize_y;
		} else if ((y + dy) >= panelSize_y) {y = 0;
		} else {y += dy;}
		
		//I forgot to do this and felt stupid after 20min of debug lol
		setPx(x);
		setPy(y);
		
		//Bullet
		if (mi.useClick()) {
			int mouseX = mi.getMouseX();
			int mouseY = mi.getMouseY();
			
			double vx = mouseX - x;
			double vy = mouseY - y;
			
			//double ratio = (double)dy/(double)dx;
			
			double angle = Math.atan2(vy, vx);
			
			//Use the player's velocity
			new ComputeBullet((int)x, (int)y, dx, dy, angle, listEditor);
			
		}
	}

	@Override
	public void kill() {
		this.getGe().kill();
		
		listEditor.scheduleComputeRemove(this);
		listEditor.scheduleGraphicsRemove(ge);
		
		this.setGe(null);
	}

	@Override
	public boolean handleCollisionLogic(ComputeEntity e) {
		if (e instanceof ComputeAsteroid) {
			health -= 10;
		}
		return true;
	}

	public double getHealth() {return health;}
	public void setHealth(double health) {this.health = health;}
	public double getMaxHealth() {return maxHealth;}
}
