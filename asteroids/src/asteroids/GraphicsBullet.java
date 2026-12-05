package asteroids;

import java.awt.Color;
import java.awt.Graphics2D;

public class GraphicsBullet extends GraphicsEntity {

	public GraphicsBullet () {}
	
	@Override
	public void paint(int x_pos, int y_pos, int scale, Graphics2D g) {
		int s = 10 * scale;
		g.setColor(Color.yellow);
		g.fillOval(x_pos - s/2, y_pos - s/2, s, s);
	}

	@Override
	public void kill() {
		this.setCe(null);
	}

}
