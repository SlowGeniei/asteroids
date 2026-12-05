package asteroids;

import java.util.Random;

public class ComputeAsteroid extends ComputeEntity {

	//per size
	final double ENTITY_WEIGHT = 5;
	final double COLLISION_RADIUS = 10;
	
	/* This value is multiplied with this entity's
	 * velocity if it is currently moving faster that
	 * its initial velocity (passed in its constructor).
	 * While the game is in a vacuum, there needs to
	 * be a place where the energy that the player
	 * introduces (by moving) can leave the system.
	 */
	final double VELOCITY_DECAY_COEFFICIENT = 0.995;
	
	final Random r = new Random();
	final double minStartingVelocity = 0.1; //Inclusive
	final double maxStartingVelocity = 3; //Exclusive
	final double minStartingSize = 1; //Inclusive
	final double maxStartingSize = 5; //Exclusive
	
	double velocity;
	double angle;
	int size;
	
	//A flag that signals asteroid death.
	//I use a flag so that child asteroids
	//have the updated vector
	boolean shouldSplit = false;
	
	public ComputeAsteroid (ListEditor listEditor, double x_pos, double y_pos, double angle, double velocity, int size) {
		this.setListEditor(listEditor);
		this.setPx(x_pos);
		this.setPy(y_pos);
		
		this.velocity = velocity;
		this.angle = angle;
		this.size = size;
		
		dx = Math.cos(angle) * velocity;
		dy = Math.sin(angle) * velocity;
		
		GraphicsAsteroid ga = new GraphicsAsteroid (size);
		this.setGe(ga);
		ga.setCe(this);
		
		listEditor.scheduleComputeAdd(this);
		listEditor.scheduleGraphicsAdd(ga);
		
		this.setWeight(ENTITY_WEIGHT * size);
		this.setCollisionRadius(COLLISION_RADIUS * size);
	}
	
	public ComputeAsteroid (ListEditor listEditor, double x_pos, double y_pos) {
		this.setListEditor(listEditor);
		this.setPx(x_pos);
		this.setPy(y_pos);
		
		velocity = (maxStartingVelocity - minStartingVelocity) * r.nextDouble() + minStartingVelocity;
		angle = Math.toRadians(365 * r.nextDouble());
		size = (int)Math.round((maxStartingSize - minStartingSize) * r.nextDouble() + minStartingSize);
		
		dx = Math.cos(angle) * velocity;
		dy = Math.sin(angle) * velocity;
		
		GraphicsAsteroid ga = new GraphicsAsteroid (size);
		this.setGe(ga);
		ga.setCe(this);
		
		listEditor.scheduleComputeAdd(this);
		listEditor.scheduleGraphicsAdd(ga);
		
		this.setWeight(ENTITY_WEIGHT * size);
		this.setCollisionRadius(COLLISION_RADIUS * size);
	}
	
	@Override
	public void tick(KeyboardInterface ki, MouseInterface mi, int panelSize_x, int panelSize_y) {
		
		if (shouldSplit) {split(); return;}
		
		double x = getPx();
		double y = getPy();
		
		//Ball wraps
		if ((x + dx) <= 0) {x = panelSize_x;
		} else if ((x + dx) >= panelSize_x) {x = 0;
		} else {x += dx;}
		
		if ((y + dy) <= 0) {y = panelSize_y;
		} else if ((y + dy) >= panelSize_y) {y = 0;
		} else {y += dy;}
		
		setPx(x);
		setPy(y);
		
		//Decay velocity back towards initial
		if (dx * dx + dy * dy > velocity * velocity) {
			dx *= VELOCITY_DECAY_COEFFICIENT;
			dy *= VELOCITY_DECAY_COEFFICIENT;
		}
	}

	@Override
	public void kill() {
		this.getGe().kill();
		
		listEditor.scheduleComputeRemove(this);
		listEditor.scheduleGraphicsRemove(this.getGe());
		
		this.setGe(null);
	}

	private void split () {
		//In degrees to easily tweak child asteroid vectors
		this.angle = Math.toDegrees(Math.atan2(dy, dx));
		this.velocity = Math.sqrt(dx*dx + dy*dy);
		
		//Simply die if to small
		if (size == 1) {
			this.kill();
			return;
		}
		
		//Spawn child asteroids
		new ComputeAsteroid (listEditor, getPx(), getPy(), Math.toRadians(angle + 20), velocity, size - 1);
		new ComputeAsteroid (listEditor, getPx(), getPy(), Math.toRadians(angle - 20), velocity, size - 1);
		
		this.kill();
	}
	
	@Override
	public boolean handleCollisionLogic(ComputeEntity e) {
		if (e instanceof ComputeBullet || e instanceof ComputePlayer) {
			shouldSplit = true;
			return false;
		}
		
		return true;
	}
}
