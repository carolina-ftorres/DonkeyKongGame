package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.utils.Point2D;

public class Sword extends Item implements Removable{
	
	private static final String IMAGE_NAME = "Sword";
	
	public Sword(Point2D point) {
		super(point,IMAGE_NAME);
	}
	
	@Override
	public int damage() {
		return 10;
	}
	
	@Override
	public void behave() {
		GameEngine.getInstance().getCurrentRoom().getHero().addDamage(damage());;
	}
		
}
