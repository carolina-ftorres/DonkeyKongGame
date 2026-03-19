package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Banana extends Item implements Movable, Removable {
	
	private static final String IMAGE_NAME = "Banana";

	public Banana(Point2D point) {
		super(point,IMAGE_NAME);
	}


	@Override
	public void move(Direction d) {
		//Point2D pontoFinal = getPosition().plus(d.asVector());
		super.setPosition( super.getPosition().plus(d.asVector())); 
		if(GameEngine.getInstance().getCurrentRoom().getHero().getPosition().equals(super.getPosition())) {
			behave();
		}
			
		
	}
	
	@Override
	public Direction calculateDirection() {
		return Direction.DOWN;
	}
	
	public int numLives() {
		return -5;
	}
	
	@Override 
	public int getLayer() {
		return 5;
	}

	@Override
	public void behave() {
		GameEngine.getInstance().getCurrentRoom().getHero().addLife(numLives());
		//GameEngine.getInstance().getCurrentRoom().removeItem(this);
	}
	
	@Override 
	public boolean falls() {
		return true;
	}

}
