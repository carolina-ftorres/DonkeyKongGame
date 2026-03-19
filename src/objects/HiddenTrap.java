package objects;

import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Point2D;


public class HiddenTrap extends Trap{
	
	private static final String IMAGE_NAME_HIDDEN= "Wall";
	

	public HiddenTrap(Point2D position) {
		super(position);
		super.setName(IMAGE_NAME_HIDDEN);
	}
	
	@Override
	public void behave() {
		if(super.getName().equals(IMAGE_NAME_HIDDEN)) {
			super.setName(Trap.IMAGE_NAME_SHOW);
			ImageGUI.getInstance().update();
		}
		super.behave();
	}
	

}
