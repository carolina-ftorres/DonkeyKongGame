
package objects;

import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public abstract class Item implements ImageTile {
	
	private Point2D position;
	private String imageName;
	
	public Item(Point2D point,String imageName) {
		position=point;
		this.imageName = imageName;
	}
	
	
	public String getName() {
		return imageName;
	}


	public void setName(String imageName) {
		this.imageName = imageName;
	}



	public Point2D getPosition() {
		return position;
	}
	
	public void setPosition(Point2D point) {
		position = point;
	}
	
	public int getLayer() {
		return 3;
	}
	
	public int damage() {
		return 0;
	}
	
	public int numLives() {
		return 0;
	}


	
	public static boolean isWithinBounds(Point2D point) {
		return point.getX()>=0 && point.getX()<=9 && point.getY()>=0 && point.getY()<=9;
	}
	
	public abstract void behave();
	
}