package asteroids;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

public class ListEditor {

	private final List<ComputeEntity> computeEntities = new ArrayList<>();
	private final List<GraphicsEntity> graphicsEntities = new CopyOnWriteArrayList<>();
	private final List<UIEntity> uiEntities = new ArrayList<>();
	
	private final List<ComputeEntity> ceScheduleAdd = new ArrayList<>();
	private final Set<ComputeEntity> ceScheduleRemove = new HashSet<>();
	private final List<GraphicsEntity> geScheduleAdd = new ArrayList<>();
	private final Set<GraphicsEntity> geScheduleRemove = new HashSet<>();
	private final List<UIEntity> uiScheduleAdd = new ArrayList<>();
	private final Set<UIEntity> uiScheduleRemove = new HashSet<>();
	
	public ListEditor () {}
	
	public void scheduleComputeAdd (ComputeEntity ce) {ceScheduleAdd.add(ce);}
	public void scheduleComputeRemove (ComputeEntity ce) {ceScheduleRemove.add(ce);}
	public void scheduleGraphicsAdd (GraphicsEntity ge) {geScheduleAdd.add(ge);}
	public void scheduleGraphicsRemove (GraphicsEntity ge) {geScheduleRemove.add(ge);}
	public void scheduleUIAdd (UIEntity ue) {uiScheduleAdd.add(ue);}
	public void scheduleUIRemove (UIEntity ue) {uiScheduleRemove.add(ue);}

	/**
	 * Call at the end of a "tick" loop to apply edits.
	 * Fails silently.
	 */
	public void applyScheduledEdits () {
		computeEntities.addAll(ceScheduleAdd);
		computeEntities.removeIf(ceScheduleRemove::contains);
		
		graphicsEntities.addAll(geScheduleAdd);
		graphicsEntities.removeIf(geScheduleRemove::contains);

		uiEntities.addAll(uiScheduleAdd);
		uiEntities.removeIf(uiScheduleRemove::contains);
		
		ceScheduleAdd.clear();
		ceScheduleRemove.clear();
		geScheduleAdd.clear();
		geScheduleRemove.clear();
		uiScheduleAdd.clear();
		uiScheduleRemove.clear();
	}

	/**
	 * DO NOT EDIT THIS LIST.
	 * Schedule edits using schedule add/remove methods
	 * @return
	 */
	public List<ComputeEntity> getComputeEntities () {return computeEntities;}
	/**
	 * DO NOT EDIT THIS LIST.
	 * Schedule edits using schedule add/remove methods
	 * @return
	 */
	public List<GraphicsEntity> getGraphicsEntities () {return graphicsEntities;}
	/**
	 * DO NOT EDIT THIS LIST.
	 * Schedule edits using schedule add/remove methods
	 * @return
	 */
	public List<UIEntity> getUIEntities () {return uiEntities;}
}
