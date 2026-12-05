package asteroids;

import java.awt.Color;
import java.awt.Graphics2D;

public class UIDataBar extends UIEntity {

	ListEditor listEditor;
	
	Color backGroundColor;
	Color emptyDataColor;
	Color fullDataColor;
	
	double maxData = 100;
	double currentData = maxData;
	
	int barHeight = 10;
	int barWidth = 100;
	
	public UIDataBar() {}
	public UIDataBar(ListEditor listEditor, Color backGroundColor, Color emptyDataColor, Color fullDataColor, int xpos, int ypos, double maxData, double currentData, int barHeight, int barWidth) {
		this.backGroundColor = backGroundColor;
		this.emptyDataColor = emptyDataColor;
		this.fullDataColor = fullDataColor;
		
		this.maxData = maxData;
		this.currentData = currentData;
		this.setX(xpos);
		this.setY(ypos);
		this.barHeight = barHeight;
		this.barWidth = barWidth;
		
		this.listEditor = listEditor;
		listEditor.scheduleUIAdd(this);
	}
	
	@Override
	public void paint(Graphics2D g, WindowManager windowManager,
			KeyboardInterface keyboardInterface, MouseInterface mouseInterface) {
		
		final int pixelBuffer = 3;
		
		int rx = getX() + windowManager.getDrawPanelXOffset();
		int ry = getY() + windowManager.getDrawPanelYOffset();
	
		
		//While less efficient, defining each variable separately is more transparent for future editing
		
		int rectangleShift = Math.round(barHeight / 2);
		
		/*background bar*/
		int[] backgroundRecPos = {rx + rectangleShift, ry};
		int[] backgroundRecSize = {barWidth - barHeight, barHeight};
		
		int[] backgroundOvalPosA = {rx, ry};
		int[] backgroundOvalSizeA = {barHeight, barHeight};
		
		int[] backgroundOvalPosB = {rx + barWidth - barHeight, ry};
		int[] backgroundOvalSizeB = {barHeight, barHeight};
		
		/*empty bar*/
		int[] emptyRecPos = {rx + rectangleShift, ry + pixelBuffer};
		int[] emptyRecSize = {barWidth - barHeight, barHeight - 2 * pixelBuffer};
		
		int[] emptyOvalPosA = {rx + pixelBuffer, ry + pixelBuffer};
		int[] emptyOvalSizeA = {barHeight - 2 * pixelBuffer, barHeight - 2 * pixelBuffer};
		
		int[] emptyOvalPosB = {rx + barWidth - barHeight + pixelBuffer, ry + pixelBuffer};
		int[] emptyOvalSizeB = {barHeight - 2 * pixelBuffer, barHeight - 2 * pixelBuffer};
		
		/*data bar*/
		int[] dataRecPos = {rx + rectangleShift, ry + pixelBuffer};
		int[] dataRecSize = {(int) (currentData > 0 ?
				Math.round((double)currentData / (double)maxData * (barWidth - barHeight)) :0),
				barHeight - 2 * pixelBuffer};
		
		int[] dataOvalPosA = {rx + pixelBuffer, ry + pixelBuffer};
		int[] dataOvalSizeA = {currentData > 0 ? barHeight - 2 * pixelBuffer : 0, currentData > 0 ? barHeight - 2 * pixelBuffer : 0};
		
		int[] dataOvalPosB = {(rx + pixelBuffer) + (int)Math.round((double)currentData / (double)maxData * (barWidth - barHeight)), ry + pixelBuffer};
		int[] dataOvalSizeB = {currentData > 0 ? barHeight - 2 * pixelBuffer : 0, currentData > 0 ? barHeight - 2 * pixelBuffer : 0};
	
//		g.setColor(Color.red);
//		g.drawRect(rx-1, ry-1, barWidth+1, barHeight+1);
		
		/*Time to paint*/
		g.setColor(backGroundColor);
		g.fillOval(backgroundOvalPosA[0], backgroundOvalPosA[1], backgroundOvalSizeA[0], backgroundOvalSizeA[1]);
		g.fillOval(backgroundOvalPosB[0], backgroundOvalPosB[1], backgroundOvalSizeB[0], backgroundOvalSizeB[1]);
		g.fillRect(backgroundRecPos[0], backgroundRecPos[1], backgroundRecSize[0], backgroundRecSize[1]);
		
		g.setColor(emptyDataColor);
		g.fillOval(emptyOvalPosA[0], emptyOvalPosA[1], emptyOvalSizeA[0], emptyOvalSizeA[1]);
		g.fillOval(emptyOvalPosB[0], emptyOvalPosB[1], emptyOvalSizeB[0], emptyOvalSizeB[1]);
		g.fillRect(emptyRecPos[0], emptyRecPos[1], emptyRecSize[0], emptyRecSize[1]);
		
		g.setColor(fullDataColor);
		g.fillOval(dataOvalPosA[0], dataOvalPosA[1], dataOvalSizeA[0], dataOvalSizeA[1]);
		g.fillOval(dataOvalPosB[0], dataOvalPosB[1], dataOvalSizeB[0], dataOvalSizeB[1]);
		g.fillRect(dataRecPos[0], dataRecPos[1], dataRecSize[0], dataRecSize[1]);
	}
	
	public Color getBackGroundColor() {return backGroundColor;}
	public void setBackGroundColor(Color backGroundColor) {this.backGroundColor = backGroundColor;}
	public Color getEmptyDataColor() {return emptyDataColor;}
	public void setEmptyDataColor(Color emptyDataColor) {this.emptyDataColor = emptyDataColor;}
	public Color getFullDataColor() {return fullDataColor;}
	public void setFullDataColor(Color fullDataColor) {this.fullDataColor = fullDataColor;}
	
	public int getBarHeight() {return barHeight;}
	public void setBarHeight(int barHeight) {this.barHeight = barHeight;}
	public int getBarWidth() {return barWidth;}
	public void setBarWidth(int barWidth) {this.barWidth = barWidth;}
	
	public double getMaxData() {return maxData;}
	public double getCurrentData() {return currentData;}
	public void setMaxData(double maxData) {this.maxData = maxData;enforceDataBounds();}
	public void setCurrentData(double currentData) {this.currentData = currentData;enforceDataBounds();}
	private void enforceDataBounds() {
		maxData = Math.max(0, maxData);
		currentData = Math.min(maxData, currentData);
	}
}
