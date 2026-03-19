package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Point2D;

public class Flag extends Item {

	private static final String IMAGE_NAME = "Flag";
	
	public Flag(Point2D point) {
		super(point,IMAGE_NAME);
	}

	@Override
	public String getName() {
		return "Flag";
	}

	@Override
	public void behave() {
		if(GameEngine.getInstance().getCurrentRoom().listBossSorted().isEmpty())
			GameEngine.getInstance().win();
	}

}
