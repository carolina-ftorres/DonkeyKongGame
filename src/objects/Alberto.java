package objects;

import pt.iscte.poo.utils.Point2D;

public class Alberto extends Hero{
	
	private static final int INITIAL_LIFE = 50;
	private static final String IMAGE_NAME = "Skeleton";
	

	public Alberto(Point2D initialPosition) {
		super(initialPosition, 50,IMAGE_NAME);
	}

	@Override
	public int getInitialLife() {
		// TODO Auto-generated method stub
		return INITIAL_LIFE;
	}
}
