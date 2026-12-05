package asteroids;

import java.awt.Container;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JFrame;

public class MouseInterface extends MouseAdapter {

	/* Values do not represent the mouse position
	 * on the actual JPanel. They are converted,
	 * using "xOffset" and "yOffset", into the
	 * renderPanel coordinate plane.
	 */
	private int mouseX = 0;
	private int mouseY = 0;
	
	private boolean leftButtonPressed = false;
	private boolean hasUnusedClick = false;
	
	private int xOffset = 0;
	private int yOffset = 0;
	
	public MouseInterface (JFrame jf) {
		Container content = jf.getContentPane();
		content.addMouseListener(this);
		content.addMouseMotionListener(this);
		content.addMouseWheelListener(this);
	}
	
	/**
	 * Returns "true" if there was an available click
	 * Returns "false" if there is not an available click
	 * @return
	 */
	public boolean useClick () {
		if (hasUnusedClick) {
			hasUnusedClick = false;
			return true;
		} else {
			return false;
		}
	}
	
	public boolean isLeftButtonPressed () {return leftButtonPressed;}
	public int getMouseX () {return mouseX;}
	public int getMouseY () {return mouseY;}
	public Point getMousePos () {return new Point (mouseX, mouseY);}

	public void setXOffset (int xOffset) {this.xOffset = xOffset;}
	public void setYOffset (int yOffset) {this.yOffset = yOffset;}

	@Override
    public void mousePressed (MouseEvent e) {
		if (!leftButtonPressed) {
			leftButtonPressed = true;
			hasUnusedClick = true;
		}
	}
	@Override
	public void mouseReleased (MouseEvent e) {
		leftButtonPressed = false;
		hasUnusedClick = false;
	}
	
	/*Upgrade following section to only update when required.
	I suspect this is overloading the event thread, as I drop
	MANY frames during large mouse movement.*/
	@Override
	public void mouseMoved (MouseEvent e) {updatePos(e);}
	@Override
	public void mouseDragged (MouseEvent e) {updatePos(e);}
	private void updatePos (MouseEvent e) {
		mouseX = e.getX() - xOffset;
	    mouseY = e.getY() - yOffset;
	}
}
