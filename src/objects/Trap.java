package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Point2D;

public class Trap extends Blocker implements Removable {
	
	protected static final String IMAGE_NAME_SHOW = "Trap";
	
	public Trap(Point2D position) {
		super( position,IMAGE_NAME_SHOW);
	}


	public int numLives() {
		return -10;
	}
	
	public void behave() {
		GameEngine.getInstance().getCurrentRoom().getHero().addLife(this.numLives());
	}

}
