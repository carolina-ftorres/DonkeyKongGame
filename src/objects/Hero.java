package objects;

import java.util.ArrayList;
import java.util.List;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class Hero extends Character {
	
	private int chances;
	private Point2D initialPosition;
	private List<Item> backpack = new ArrayList<>();
	
	
	public Hero(Point2D initialPosition, int life,String imageName){
		super(initialPosition,life,Character.INITIAL_DAMAGE,imageName);
		this.chances = 3;
		this.initialPosition = initialPosition;
	}
	
	

	public Point2D getInitialPosition() {
		return initialPosition;
	}



	public int getChances() {
		return chances;
	}

	public void setChances(int chances) {
		this.chances = chances;
	}
	
	
	public void decreaseChances() {
		this.chances --;
	}

	public void addItemToBackPack(Item i) {
		backpack.add(i);
	}
	
	
	public List<Item> getBackpack() {
		return backpack;
	}



	public void setBackpack(List<Item> backpack) {
		this.backpack = backpack;
	}



	public void placeItemFromBackPack(int k, int tick) {
		List<Item> toRemove = new ArrayList<>();
		if(backpack.isEmpty()) {
			return;
		}
		for(Item i: backpack) {
			if(k == 'B' && i instanceof Bomb  ) {
				i.setPosition(position);
				GameEngine.getInstance().getCurrentRoom().addObject(i);
				ImageGUI.getInstance().update();
				((Bomb) i).trigger(tick);
				toRemove.add(i);
			}
				
		}
		backpack.removeAll(toRemove);
	}

	public void move(Direction d) { //add Villain
		Point2D pontoFinal = super.position.plus(d.asVector());
		if(super.isValid(pontoFinal,d)) {
			super.position = pontoFinal;
		List<ImageTile> toRemove = new ArrayList<>();
		List<Item> itensPosicao = GameEngine.getInstance().getCurrentRoom().getItems(pontoFinal);
		if(!itensPosicao.isEmpty())
			for(Item item : itensPosicao) {
				item.behave();
				if(item instanceof Removable) toRemove.add(item);
			}
		GameEngine.getInstance().getCurrentRoom().removeObjects(toRemove);
		return;
		}else if(GameEngine.getInstance().getCurrentRoom().getCharacter(pontoFinal) != null) {
			this.interact(GameEngine.getInstance().getCurrentRoom().getCharacter(pontoFinal));
		}
	}
	
	public boolean isFalling(Hero hero) {
		List<Stopable> stopables = GameEngine.getInstance().getCurrentRoom().getStopables(hero.getPosition().plus(Direction.DOWN.asVector()));
		if(stopables.isEmpty()) return true;
		return false;
	}
	
	public void fall() {   // depois mudar ImageTile obj
		move(Direction.DOWN);
	}
	
	public void belowTrap() {
		List<Stopable> stopables = GameEngine.getInstance().getCurrentRoom().getStopables(getPosition().plus(Direction.DOWN.asVector()));
		if(stopables.isEmpty()) return;
		for(Stopable stop : stopables)
			if(stop instanceof Trap) 
			((Trap) stop).behave();
	}
	
	public void restart() {
		super.setLife(getInitialLife());
		super.setDamage(Character.INITIAL_DAMAGE);
		super.setPosition(initialPosition);
		
	}
	
	public void setAtributes (int[] atributes) {
		setChances(atributes[0]);
		super.setDamage(atributes[1]);
		super.setLife(atributes[2]);
	}
	
	public abstract int getInitialLife();
	
}
