package asteroids;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CollisionHandler {

	record CellKey (long x, long y) {}
	
	private final ListEditor listEditor;
	private final double cellSize = 100;
	
	private final Map<CellKey, List<ComputeEntity>> map = new HashMap<>();
	private final int[][] ADJACENT = {{1,0},{-1,1},{0,1},{1,1}};
	
	public CollisionHandler (ListEditor listEditor) {
		this.listEditor = listEditor;
	}
	
	private long collapse (int n) {return (long) Math.floor(n/cellSize);}
	
	// O(n)
	public void rebuildMap () {

		map.clear();
		List<ComputeEntity> entities;
		if ((entities = listEditor.getComputeEntities()) == null) {return;}
		
		for (ComputeEntity ce : entities) {
			
			CellKey key = new CellKey(collapse(ce.getPos_x()),collapse(ce.getPos_y()));
			map.computeIfAbsent(key, k -> new ArrayList<ComputeEntity>()).add(ce);
		}
	}
	
	public void checkCollisionsSlow () {
		List<ComputeEntity> entities;
		if ((entities = listEditor.getComputeEntities()) == null) {return;}
		
		int size = entities.size();
		
		for (int i = 0; i < size; i++) {
			for (int j = i + 1; j < size; j++) {
				test(entities.get(i), entities.get(j));
			}
		}
	}
	
	//Checks for collisions between all compute entities
	//Only checks between entities that are "close", where "close" is defined by cellSize
	public void checkCollisions () {
		for (Map.Entry<CellKey, List<ComputeEntity>> entry : map.entrySet()) {

			long cx = entry.getKey().x;
			long cy = entry.getKey().y;

			List<ComputeEntity> here = entry.getValue();

			//Check within this cell
			for (int i = 0; i < here.size(); i++) {
				for (int j = i+1; j < here.size(); j++) {
					test (here.get(i), here.get(j));
				}
			}
			
			//Check adjacent cells
			for (int[] offset : ADJACENT) {
				
				CellKey key = new CellKey(cx + offset[0], cy + offset[1]);
				List<ComputeEntity> there = map.get(key);
				if (there == null || there.isEmpty()) {continue;}
				
				for (ComputeEntity hereEntity : here) {
					for (ComputeEntity thereEntity : there) {
						test (hereEntity, thereEntity);
					}
				}
			}
		}
	}
	
	private void test (ComputeEntity a, ComputeEntity b) {a.handleCollision(a,b);}
}
