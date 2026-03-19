package objects;



import pt.iscte.poo.utils.Point2D;

public class Manel extends Hero {
	
	private static final int INITIAL_LIFE = 100;
	private static final String IMAGE_NAME = "JumpMan";

	public Manel(Point2D position) {
		super(position,INITIAL_LIFE,IMAGE_NAME);
	}
	

	@Override
	public int getInitialLife() {
		// TODO Auto-generated method stub
		return INITIAL_LIFE;
	}

	


	
}
