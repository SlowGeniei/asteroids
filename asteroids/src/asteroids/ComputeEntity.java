package asteroids;

import java.util.ArrayList;

public abstract class ComputeEntity {

	public final double MAX_VELOCITY = 10;
	
	GraphicsEntity ge;
	
	//These the actual renderPanel screen position
	private int pos_x = 0;
	private int pos_y = 0;
	
	//These should be the above values, but with a
	//fractional component.
	private double px = 0;
	private double py = 0;
	
	double dx = 0;
	double dy = 0;
	
	//Used in physic calculation
	private double weight = 1;
	private double collisionRadius = 1;
	
	ListEditor listEditor;
	
	public abstract void tick (KeyboardInterface ki, MouseInterface mi, int panelSize_x, int panelSize_y);
	public abstract void kill ();
	public abstract boolean handleCollisionLogic(ComputeEntity e);
	public void handleCollision(ComputeEntity a, ComputeEntity b) {
		
		/*Check distance first. If to far, immediately return*/
		//Position retrieval
		double ax = a.getPx();
		double ay = a.getPy();
		double bx = b.getPx();
		double by = b.getPy();
		
		//Vector from a to b
		double dx = bx - ax;
		double dy = by - ay;
		
		//Safeguard against being on top of each other
		if (dx + dy == 0) {dx = 1; dy = 0;}
		
		//Doing this so no Math.sqrt is required pre-collision check
		double distanceSquared = dx*dx + dy*dy;
		double radiusDistance = a.getCollisionRadius() + b.getCollisionRadius();
		
		//Keep in mind this a negative check. The comparator is correct for this implementation.
		if (distanceSquared > radiusDistance * radiusDistance) {return;}
		
		/*Now we actually handle the collision*/
		
		//If the collision results in death for both entities, don't waste compute.
		//I have to compute the booleans separately because an if statement will
		//fail early if "a" fails the collision logic, meaning b never gets called.
		//(ask me how I found out)
		boolean aCollisionReturn = a.handleCollisionLogic(b);
		boolean bCollisionReturn = b.handleCollisionLogic(a);
		if (!aCollisionReturn && !bCollisionReturn) {return;}
		
		//Velocity retrieval
		double adx = a.dx;
		double ady = a.dy;
		double bdx = b.dx;
		double bdy = b.dy;
		
		//Calculating the actual distance now
		double dist = Math.sqrt(distanceSquared);
		
		//Unit vector from a to b
		double ux = dx / dist;
		double uy = dy / dist;
		
		//Get outside of overlap with weight in mind
		double overlap = radiusDistance - dist;
		double total = a.getWeight() + b.getWeight();
		ax -= ux * overlap * b.getWeight() / total;
		ay -= uy * overlap * b.getWeight() / total;
		bx += ux * overlap * a.getWeight() / total;
		by += uy * overlap * a.getWeight() / total;
		
		//Dot product for normal velocity
		double n1 = adx * ux + ady * uy;
		double n2 = bdx * ux + bdy * uy;
		if (n1 - n2 <= 0) {return;} //Already separating
		
		//Calculate
		double j = 2 * (n1 - n2) / (1/a.getWeight() + 1/b.getWeight());
		adx -= (j / a.getWeight()) * ux;
		ady -= (j / a.getWeight()) * uy;
		bdx += (j / b.getWeight()) * ux;
		bdy += (j / b.getWeight()) * uy;
		
		//Save
		a.setPx(ax);
		a.setPy(ay);
		b.setPx(bx);
		b.setPy(by);
		a.dx = adx;
		a.dy = ady;
		b.dx = bdx;
		b.dy = bdy;
		
	}
	
	private static final double EPSILON = 1e-9; //Maybe use in boundary checks?
	private double inv (double n) {return 1.0 / n;}

	public int getPos_x () {return pos_x;}
	public int getPos_y () {return pos_y;}
	public void setPos_x (int pos_x) {
		this.pos_x = pos_x;
		px = px%1 + (double)pos_x; //Preserve fraction
	}
	public void setPos_y (int pos_y) {
		this.pos_y = pos_y;
		py = py%1 + (double)pos_y;
	}
	
	public double getPx () {return px;}
	public double getPy () {return py;}
	public void setPx (double px) {
		this.px = px;
		pos_x = (int) px;
	}
	public void setPy (double py) {
		this.py = py;
		pos_y = (int) py;
	}
	public void changePx (double dx) {
		this.px += dx;
		pos_x = (int) px;
	}
	public void changePy (double dy) {
		this.py += dy;
		pos_y = (int) py;
	}
	
	public GraphicsEntity getGe () {return ge;}
	public void setGe (GraphicsEntity ge) {this.ge = ge;}
	
	public ListEditor getListEditor () {return listEditor;}
	public void setListEditor (ListEditor listEditor) {this.listEditor = listEditor;}
	
	public double getWeight() {return weight;}
	public void setWeight(double weight) {this.weight = weight;}
	public double getCollisionRadius() {return collisionRadius;}
	public void setCollisionRadius(double collisionRadius) {this.collisionRadius = collisionRadius;}
}
