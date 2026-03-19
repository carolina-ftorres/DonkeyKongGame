package objects;

import java.util.List;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Bat extends Villain {
	
	private static final String IMAGE_NAME = "Bat";
	private static final int LIFE = 1; 

	public Bat(Point2D point) {
		super(point, LIFE, IMAGE_NAME);
	}

	

	@Override
	public Direction calculateDirection() {
		List<Stopable> stopables = GameEngine.getInstance().getCurrentRoom().getStopables(getPosition().plus(Direction.DOWN.asVector()));
		if(!stopables.isEmpty()) {
			for(Stopable stop : stopables)
				if(stop instanceof Lader) 
					return Direction.DOWN;
		}
		return Villain.randomMove();
	}
	
	
	@Override
	public void interact(Character c) {
		super.interact(c);
		super.setLife(0);
	}
	
	
	
}
