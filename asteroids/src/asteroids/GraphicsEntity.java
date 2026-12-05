package asteroids;

import java.awt.Graphics2D;

public abstract class GraphicsEntity {

	/*The position is pulled by the caller from this compute entity.
	If ce is null, the entity is likely a visual effect with separate position logic.*/
	ComputeEntity ce;
	public abstract void paint (int x_pos, int y_pos, int scale, Graphics2D g);
	public abstract void kill ();
	
	public ComputeEntity getCe() {return ce;}
	public void setCe(ComputeEntity ce) {this.ce = ce;}
}
