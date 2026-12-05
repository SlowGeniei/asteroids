package asteroids;

import java.awt.Color;

import javax.swing.JFrame;

public class Game {

	UIDataBar healthBar;
	ComputePlayer player;
	
	JFrame jf;
	KeyboardInterface ki;
	MouseInterface mi;
	RenderPanel rp;
	ComputeProcessor cp;
	WindowManager wm;
	ListEditor listEditor;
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
	
	public Game (ListEditor listEditor, JFrame jf, KeyboardInterface ki, MouseInterface mi, RenderPanel rp, ComputeProcessor cp, WindowManager wm, CollisionHandler ch) {
		this.listEditor = listEditor;
		this.jf = jf;
		this.ki = ki;
		this.mi = mi;
		this.rp = rp;
		this.cp = cp;
		this.wm = wm;
		this.ch = ch;
		
		initializeUI();
		setup();
	}
	
	public void tick() {
		numTicksSinceLastUpdate++;
		if (numTicksSinceLastUpdate >= FPSupdateTicks) {
			
			double time = (System.currentTimeMillis() - timeOfLastDisplay) / 1000.0;
			double numFrames = rp.getTicks();
			double numTicks = cp.getTicks();
			jf.setTitle("FPS: " + (numFrames - latestUpdateFrames) / time + "; TPS: " + (numTicks - latestUpdateTicks) / time + "; " + tickDisplayAnimation[numDisplays % 4]);
			
			timeOfLastDisplay = System.currentTimeMillis();
			
			latestUpdateFrames = numFrames;
			latestUpdateTicks = numTicks;
			
			numTicksSinceLastUpdate = -1;
			
			numDisplays++;
		}
		
		//tick all compute entities
		for (ComputeEntity e : listEditor.getComputeEntities()) {
			e.tick(ki, mi, wm.getDrawPanelSizeX(), wm.getDrawPanelSizeY());
		}
		
		//update ui
		healthBar.setCurrentData(player.getHealth());
		
		ch.rebuildMap();
		ch.checkCollisions();
		
		listEditor.applyScheduledEdits();
	}
	
	private void initializeUI () {
		healthBar = new UIDataBar (listEditor, Color.BLACK, Color.RED, Color.GREEN, 25, 25, 100, 100, 20, 100);
	}
	
	private void setup () {
		player = new ComputePlayer (450, 250, listEditor);
		for (int i = 0; i < 5; i++) {new ComputeAsteroid (listEditor, 0, 0);}
	}
}