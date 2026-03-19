package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Point2D;

public class Door extends Item {

	private static final String CLOSE = "DoorClosed";
	private static final String OPEN = "DoorOpen";
	
	public Door(Point2D point) {
		super(point,CLOSE);
	}

	public void openDoor() {
		super.setName(OPEN);
	}

	@Override
	public void behave() {
		if(super.getName().equals(OPEN)) GameEngine.getInstance().win();
	}

}
