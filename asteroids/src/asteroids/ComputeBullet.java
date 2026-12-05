package asteroids;

import java.util.ArrayList;

public class ComputeBullet extends ComputeEntity {

	//Read comments in "kill()" method
	boolean dead = false;
	
	final double WEIGHT = 2;
	final double COLLISION_RADIUS = 5;
	
	int livedInTicks = 0;
	
	final int additionalSpeed = 14;
	final int lifeSpanInTicks = 60;
	
	public ComputeBullet (int posX, int posY, double vx, double vy, double direction, ListEditor listEditor) {
		
		GraphicsEntity gb = new GraphicsBullet();
		gb.setCe(this);
		this.setGe(gb);
		
		listEditor.scheduleComputeAdd(this);
		listEditor.scheduleGraphicsAdd(gb);
		
		super.setListEditor(listEditor);
		
		super.setPos_x(posX);
		super.setPos_y(posY);
		
		dx = vx + (double)additionalSpeed * Math.cos(direction);
		dy = vy + (double)additionalSpeed * Math.sin(direction);
		
		this.setWeight(WEIGHT);
		this.setCollisionRadius(COLLISION_RADIUS);
	}

	@Override
	public void tick(KeyboardInterface ki, MouseInterface mi, int panelSize_x, int panelSize_y) {
		
		if (livedInTicks >= lifeSpanInTicks) {
			this.kill();
			return;
		}
		
		//x/y pull from super class
		double x = getPx ();
		double y = getPy ();
		
		//Ball wraps
		if ((x + dx) <= 0) {x = panelSize_x;
		} else if ((x + dx) >= panelSize_x) {x = 0;
		} else {x += dx;}
		
		if ((y + dy) <= 0) {y = panelSize_y;
		} else if ((y + dy) >= panelSize_y) {y = 0;
		} else {y += dy;}

		setPx(x);
		setPy(y);
		
		livedInTicks++;
	}

	@Override
	public void kill() {
		
		/* Occasionally a bullet will come in contact
		 * with more than one death-provoking entities
		 * in a single tick. The "dead" boolean
		 * protects against the null pointer exception
		 * that "getGe()" will produce in this case.
		 */
		if (!dead) {dead = true;}
		else {return;}
		
		this.getGe().kill();
		
		listEditor.scheduleComputeRemove(this);
		listEditor.scheduleGraphicsRemove(this.getGe());
		
		this.setGe(null);
	}

	@Override
	public boolean handleCollisionLogic(ComputeEntity e) {
		
		if (e instanceof ComputeAsteroid) {
			this.kill();
			return false;
		}
		
		return true;
	}
}
