package asteroids;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Asteroids {
	
	//Change tick and render thread to only add/remove entities from the array lists at the end of each tick.
	
	JFrame jf;
	KeyboardInterface ki;
	MouseInterface mi;
	RenderPanel rp;
	ComputeProcessor cp;
	WindowManager wm;
	CollisionHandler ch;
	
	int targetFPS = 120;
	
	//FPS and TPS display logic variables
	final char[] tickDisplayAnimation = {'-','\\','|','/'};
	int numDisplays = 0;
	long timeOfLastDisplay = 0;
	final int FPSupdateTicks = targetFPS;
	int numTicksSinceLastUpdate = 0;
	double latestUpdateFrames = 0;
	double latestUpdateTicks = 0;
	
	ListEditor listEditor;
	
	Game game;
	
	public Asteroids () {
	
		listEditor = new ListEditor();
		
		//This start order is CURSED. Edit with care.
		
		jf = new JFrame();
		
		ki = new KeyboardInterface(jf);
		mi = new MouseInterface(jf);
		
		wm = new WindowManager(jf, rp, mi);
		
		rp = new RenderPanel(wm.getDrawPanelSizeX(), wm.getDrawPanelSizeY(), targetFPS, (g,w,h) -> {

			/*Foreground*/
			g.setColor(Color.DARK_GRAY);
			g.fillRect(wm.getDrawPanelXOffset(), wm.getDrawPanelYOffset(), wm.getDrawPanelSizeX(), wm.getDrawPanelSizeY());
			
			/*Draw graphics entities*/
			List<GraphicsEntity> gEntities = listEditor.getGraphicsEntities();
			if (gEntities != null) {
				for (GraphicsEntity e : gEntities) {
					ComputeEntity ce = e.getCe();
					if (ce != null) {
						e.paint(ce.getPos_x() + wm.getDrawPanelXOffset(), ce.getPos_y() + wm.getDrawPanelYOffset(), 1, g);
					}
				}
			}
			
			/*Background*/
			g.setColor(Color.BLACK);
			
			//Vertical bars
			g.fillRect(0, 0, wm.getDrawPanelXOffset(), wm.getPanelSizeY());
			g.fillRect(wm.getPanelSizeX() - wm.getDrawPanelXOffset(), 0, wm.getDrawPanelXOffset(), wm.getPanelSizeY());
			//Horizontal bars
			g.fillRect(0, 0, wm.getPanelSizeX(), wm.getDrawPanelYOffset());
			g.fillRect(0, wm.getPanelSizeY() - wm.getDrawPanelYOffset(), wm.getPanelSizeX(), wm.getDrawPanelYOffset());
			
			//g.fillOval(mi.getMouseX() + wm.getDrawPanelXOffset(), mi.getMouseY() + wm.getDrawPanelYOffset(), 5, 5);
			
			/*Draw UI elements*/
			List<UIEntity> uiEntities = listEditor.getUIEntities();
			if (uiEntities != null) {
				for (UIEntity e : uiEntities) {
					e.paint(g, wm, ki, mi);
				}
			}
		});
		
		cp = new ComputeProcessor (targetFPS, this);
		
		jf.add(rp);
		jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		jf.pack();
		jf.setVisible(true);
		
		wm.setRenderPanel(rp);
		wm.update(wm.getPanelSizeX(), wm.getPanelSizeY());
		
		ch = new CollisionHandler(listEditor);
		
		game = new Game (listEditor, jf, ki, mi, rp, cp, wm, ch);
	}
	
	public void tick () {game.tick();}
	
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
		    @Override
		    public void run() {new Asteroids();}
		});
	}
}
