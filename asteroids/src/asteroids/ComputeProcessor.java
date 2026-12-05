package asteroids;

import java.util.concurrent.locks.LockSupport;

public class ComputeProcessor extends Thread {
	
	double ticks = 0;
	
	final long targetFPS;
	final long frameTime;
	final long FRAME_TIME_NS;
	
	Asteroids main;
	
	boolean isRunning = true;
	
	public ComputeProcessor (int targetFPS, Asteroids main) {
		this.targetFPS = targetFPS;
		if (targetFPS > 1000 || targetFPS <= 0) {
			this.frameTime = 0;
		} else {this.frameTime = 1000 / targetFPS;}
		
		this.FRAME_TIME_NS = this.frameTime * 1_000_000;
		
		this.main = main;
	}
	
	public double getTicks () {return ticks;}
	
	public void stopThread() {isRunning = false;}
	
	@Override
	public void run () {
		//The infinite loop
		while (isRunning) {
			long startTime = System.nanoTime();
			long endTime = startTime + FRAME_TIME_NS;
			
			main.tick();
			
			//This block makes sure each frame takes - at minimum - FRAME_TIME milliseconds
			long totalTime = System.nanoTime() - startTime;
			if (totalTime < FRAME_TIME_NS) {
				
				long sleepingTime = FRAME_TIME_NS - totalTime;
				
				//Sleep until close
				if (sleepingTime > 1_500_000) {LockSupport.parkNanos(sleepingTime - 1_500_000);}
				
				//Spin for the rest
				while (System.nanoTime() < endTime) {
					Thread.onSpinWait();
				}
			}
			
			ticks++;
		}
	}
}
