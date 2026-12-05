package asteroids;

import java.awt.Color;
import java.awt.Graphics2D;

public class GraphicsAsteroid extends GraphicsEntity {

	final int size;
	
	public GraphicsAsteroid (int size) {
		this.size = size;
	}
	
	@Override
	public void paint(int x_pos, int y_pos, int scale, Graphics2D g) {
		int pixelSize = 20*size;
		g.setColor(Color.MAGENTA);
		g.fillOval(x_pos-pixelSize/2, y_pos-pixelSize/2, pixelSize, pixelSize);
	}

	@Override
	public void kill() {
		this.setCe(null);
	}

}
