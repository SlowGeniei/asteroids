package asteroids;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashSet;
import java.util.Set;
import javax.swing.JFrame;

public class KeyboardInterface extends KeyAdapter {

	JFrame jf;
	Set<Integer> pressed;
	
	public KeyboardInterface (JFrame jf) {
		this.jf = jf;
		this.pressed = new HashSet<>();
		
		jf.addKeyListener(this);
	}
	
	@Override
	public void keyPressed(KeyEvent e) {pressed.add(e.getKeyCode());}
	@Override
	public void keyReleased(KeyEvent e) {pressed.remove(e.getKeyCode());}
	
	public Set<Integer> getPressed () {return pressed;}
	public boolean isPressed (Integer key) {
		if (pressed.contains(key)) {
			return true;
		} else {return false;}
	}
}
