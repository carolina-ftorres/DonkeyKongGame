package objects;

import pt.iscte.poo.utils.Point2D;

public class Joaquina extends Hero{
	
	private static final int INITIAL_LIFE = 150;
	private static final String IMAGE_NAME = "Princess";

	public Joaquina(Point2D initialPosition) {
		super(initialPosition, 150,IMAGE_NAME);
	}

	
	@Override
	public int getInitialLife() {
		return INITIAL_LIFE;
	}
	
	
}
