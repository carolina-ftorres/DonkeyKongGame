package objects;

import java.util.ArrayList;
import java.util.List;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public class Bomb extends Item implements Stopable, Removable, Changeable {
	
	private boolean triggered;
	private static final int INTERVAL = 5;
	private static final String NORMAL = "Bomb";
	private static final String EXPLODING = "BombExploding";
	private int timeToExplode = 1000;

	public Bomb(Point2D point) {
		super(point, NORMAL) ;
	}

	@Override
	public void behave() {
		if (!triggered) {
			GameEngine.getInstance().getCurrentRoom().getHero().addItemToBackPack(this);
		}
	}
	
	@Override
	public boolean stops() {
		return triggered;
	}
	
	public void trigger(int tick) {
		timeToExplode = tick + INTERVAL;
		triggered = true;
		super.setName(EXPLODING);
	}

	@Override
	public int getTimeToChange() {
		return timeToExplode;
	}

	@Override
	public void change() {}
	
	@Override
	public List<ImageTile> toRemove(){
		List<Point2D> positionsNear = super.getPosition().getNeighbourhoodPoints();
		List <ImageTile> toRemove = new ArrayList<>();
		toRemove.add(this);
		for(Point2D ponto : positionsNear) {
			if(GameEngine.getInstance().getCurrentRoom().getHero().getPosition().equals(ponto))
				GameEngine.getInstance().lose(GameEngine.getInstance().getCurrentRoom().getHeroType());
			for(ImageTile i: GameEngine.getInstance().getCurrentRoom().getObjects()) {
				if(i.getPosition().equals(ponto) && i instanceof Removable)
					toRemove.add(i);
			}
		}
		return toRemove;
	}

}
