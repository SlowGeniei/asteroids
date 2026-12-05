package asteroids;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.JFrame;

public class WindowManager extends ComponentAdapter {

	//Panel size logic
	private final int[] panelSizeRatio = {16,9};
	private int size = 90;
	
	//Initial drawing size
	volatile int drawPanelSizeX = size * panelSizeRatio[0];
	volatile int drawPanelSizeY = size * panelSizeRatio[1];
	
	//Initial real size
	volatile int panelSizeX = size * panelSizeRatio[0];
	volatile int panelSizeY = size * panelSizeRatio[1];
	
	//The offset of the drawPanel origin from the real origin
	int drawPanelXOffset = 0;
	int drawPanelYOffset = 0;
	
	RenderPanel renderPanel;
	MouseInterface mouseInterface;
	boolean panelSet = false;

	public WindowManager (JFrame jf, RenderPanel rp, MouseInterface mi) {
		
		this.renderPanel = rp;
		this.mouseInterface = mi;
		
		//Use the content pane because the JF includes the margins
		Container content = jf.getContentPane();
		content.addComponentListener(this);
	}
	
	@Override
	public void componentResized (ComponentEvent ce) {
		update (ce.getComponent().getWidth(), ce.getComponent().getHeight());
	}
	
	public void update (int w, int h) {
		
		//Grabbing the new actual size
		panelSizeX = w;
		panelSizeY = h;
		
		//Logic to fit and center a 16,9 draw panel inside the actual JFrame
		int horizontalSize = panelSizeX / panelSizeRatio[0];
		int verticalSize = panelSizeY / panelSizeRatio[1];
		size = Math.max(1, Math.min(horizontalSize, verticalSize));
		
		drawPanelSizeX = size * panelSizeRatio[0];
		drawPanelSizeY = size * panelSizeRatio[1];
		
		//Integer truncation check
		drawPanelSizeX = Math.abs(drawPanelSizeX - panelSizeX) < 2 ? panelSizeX : drawPanelSizeX;
		drawPanelSizeY = Math.abs(drawPanelSizeY - panelSizeY) < 2 ? panelSizeY : drawPanelSizeY;
		
		drawPanelXOffset = (panelSizeX - drawPanelSizeX) / 2;
		drawPanelYOffset = (panelSizeY - drawPanelSizeY) / 2;
		
		if (panelSet) {renderPanel.setFrameSize(new Dimension(panelSizeX, panelSizeY));}
		
		mouseInterface.setXOffset(drawPanelXOffset);
		mouseInterface.setYOffset(drawPanelYOffset);
	}
	
	public void setRenderPanel (RenderPanel rp) {
		this.renderPanel = rp;
		panelSet = true;
	}
	public int getDrawPanelXOffset() {return drawPanelXOffset;}
	public int getDrawPanelYOffset() {return drawPanelYOffset;}
	public int getDrawPanelSizeX() {return drawPanelSizeX;}
	public int getDrawPanelSizeY() {return drawPanelSizeY;}
	public int getPanelSizeX() {return panelSizeX;}
	public int getPanelSizeY() {return panelSizeY;}
}
