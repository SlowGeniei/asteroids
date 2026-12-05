package asteroids;

import java.awt.Color;
import java.awt.Graphics2D;

public class GraphicsPlayer extends GraphicsEntity{

	public GraphicsPlayer () {}
	
	@Override
	public void paint(int x_pos, int y_pos, int scale, Graphics2D g) {
		int s = 20 * scale;
		g.setColor(Color.BLUE);
		g.fillOval(x_pos - s/2, y_pos - s/2, s, s);
	}

	@Override
	public void kill() {
		// TODO Auto-generated method stub
		
	}

}
