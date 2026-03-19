package objects;


import pt.iscte.poo.utils.Point2D;

public class Lader extends Blocker{
	
	protected static final String IMAGE_NAME = "Stairs";

	public Lader(Point2D position) {
		super( position,IMAGE_NAME);
	}

	@Override
	public boolean canClimb() {
		return true;
	}
}
