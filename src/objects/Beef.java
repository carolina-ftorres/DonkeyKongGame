package objects;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.utils.Point2D;

public class Beef extends Item implements Removable,Changeable {
	
	private static final String NORMAL = "GoodMeat";
	private static final String ROTTEN = "BadMeat";
	private static final int INTERVAL = 10;
	private int timeToRot;
	

	public Beef(Point2D point,int tick) {
		super(point,NORMAL);
		this.timeToRot = tick + INTERVAL;
	}
	
	

	public int numLives() {
		return 20;
	}

	@Override
	public void behave() {
		if(super.getName().equals(NORMAL)) GameEngine.getInstance().getCurrentRoom().getHero().addLife(numLives());
		else GameEngine.getInstance().getCurrentRoom().getHero().addLife(-numLives());
	}

	public void change() {
		super.setName(ROTTEN);
		ImageGUI.getInstance().update();
	}


	@Override
	public int getTimeToChange() {
		return timeToRot;
	}

	
}
