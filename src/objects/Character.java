package objects;

import java.util.List;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public abstract class Character implements Movable, ImageTile, Stopable{
	protected Point2D position;
	protected int life; //para que o hero e o vilao tenham
	protected int damage;
	protected String imageName;
	protected static final int INITIAL_DAMAGE = 10;
	
	
	public Character(Point2D position, int lives, int damage,String imageName) {
		this.position = position;
		this.life = lives;
		this.damage = damage;
		this.imageName = imageName;
	}
	
	public Point2D getPosition() {
		return position;
	}
	
	public void setPosition(Point2D position) {
		this.position = position;
	}
	
	public int getLayer() {
		return 4;
	}
	
	public int getDamage() {
		return damage;
	}

	public void addDamage(int damage) {
		this.damage += damage;
	}
	
	public void setDamage(int damage) {
		this.damage = damage;
	}

	
	public int getLife() {
		return life;
	}
	
	
	public void setLife(int life) {
		this.life = life;
	}

	public void addLife(int life) {
		this.life+=life;
	}
	
	public void subLife(int damage) {
		this.life -= damage;
	}
	

	public void interact(Character c) {
		c.subLife(this.getDamage());
	}
	
	public String getName() {
		return imageName;
	}
	
	
	
	public boolean isValid(Point2D pontoFinal,Direction d) {
		if(!isWithinBounds(pontoFinal)) return false;
		List<Stopable> stopables = GameEngine.getInstance().getCurrentRoom().getStopables(pontoFinal);
		for(Stopable stop : stopables) {
			if(!stop.stops()) continue;
			if(d == Direction.UP && !stop.canClimb()) return false;
			if(d == Direction.DOWN && !stop.canClimb()) return false;
			if((d == Direction.LEFT || d==Direction.RIGHT) && !stop.canClimb()) return false;
			
		}
		return true;
	}
	
	public static boolean isWithinBounds(Point2D point) {
		return point.getX()>=0 && point.getX()<=9 && point.getY()>=0 && point.getY()<=9;
	}
	
	public abstract void move(Direction d);
	

	
}
