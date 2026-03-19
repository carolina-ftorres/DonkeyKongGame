package objects;

import java.util.ArrayList;
import java.util.List;

import pt.iscte.poo.game.GameEngine;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Point2D;

public class Kong  extends Villain implements Throws,Boss{

	private static final int INITIAL_LIFE = 100; 
	private static final String IMAGE_NAME = "DonkeyKong";
	private double randomness;
	
	public Kong(Point2D point, double r) {
		super(point,INITIAL_LIFE,IMAGE_NAME);
		randomness = r;
	}


	public List<ImageTile> drops(int tick,int intervalo, int index) {
		List<ImageTile> toAdd = new ArrayList<>();
		if((tick + index) % intervalo == 0) {
			toAdd.add(new Banana(this.getPosition()));
		}
		return toAdd;
	}
	

	
	public Direction calculateDirection() {
		double num = Math.random();
		if ( num < randomness ) return Villain.randomMove();
		else return Villain.aproachMove(this.position);
	}
	
	
}
