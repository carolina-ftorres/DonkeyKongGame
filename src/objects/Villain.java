package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class Villain extends Character implements Removable {

	
	
	public Villain(Point2D point,int life, String imageName) {
		super(point,life,Character.INITIAL_DAMAGE,imageName);
	}


	public void move(Direction d) {
		Point2D pontoFinal = position.plus(d.asVector());
		if(super.isValid(pontoFinal,d)) {
			position = pontoFinal;
			return;
		}	
		else if(GameEngine.getInstance().getCurrentRoom().getCharacter(pontoFinal) != null) {
			this.interact(GameEngine.getInstance().getCurrentRoom().getCharacter(pontoFinal));
		}
		
	}
	
	public abstract Direction calculateDirection();
	
	protected static Direction randomMove() {
		while(true) {
			Direction d = Direction.random();
			if(d != Direction.DOWN && d != Direction.UP)
				return d;
		}
	}
	
	protected static Direction aproachMove(Point2D position) {
		int positionXHero = GameEngine.getInstance().getCurrentRoom().getHero().getPosition().getX();
		if ( position.getX() < positionXHero ) return Direction.RIGHT;
		else return Direction.LEFT;
	}
	
	@Override
	public void interact(Character c) {
		c.subLife(this.getDamage());
	}
	
}
