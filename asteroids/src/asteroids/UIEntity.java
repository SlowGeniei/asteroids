package asteroids;

import java.awt.Graphics2D;

public abstract class UIEntity {

	private int x = 0;
	private int y = 0;
	
	public abstract void paint (Graphics2D g, WindowManager windowManager, KeyboardInterface keyboardInterface, MouseInterface mouseInterface);
	
	public int getX() {return x;}
	public void setX(int x) {this.x = x;}
	public int getY() {return y;}
	public void setY(int y) {this.y = y;}
	
}
