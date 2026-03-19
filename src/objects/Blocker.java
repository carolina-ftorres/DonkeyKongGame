package objects;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public abstract class Blocker implements ImageTile, Stopable{
	//private final boolean canClimb;
	private final Point2D position;
	private String imageName;
	
	
	public Blocker( Point2D position,String imageName) {
		this.position = position;
		this.imageName = imageName;
	}

	public String getName() {
		return imageName;
	}
	
	public void setName(String imageName) {
		this.imageName=imageName;
	}


	@Override
	public int getLayer() {
		return 2;
	}

	@Override
	public Point2D getPosition() {
		return position;
	}


	public int numLives() {
		return 0;
	}
	
	
}
