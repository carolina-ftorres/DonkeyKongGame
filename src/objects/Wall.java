package objects;

import pt.iscte.poo.utils.Point2D;

public class Wall extends Blocker {
	
	protected static final String IMAGE_NAME = "Wall";
	
	public Wall(Point2D position) {
		super(position,IMAGE_NAME);
	}

}
