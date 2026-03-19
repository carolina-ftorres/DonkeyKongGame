package objects;

import pt.iscte.poo.utils.Direction;

public interface Movable {
		
	public default boolean falls() {
		return false;
	}
	public void move(Direction d);
	public default Direction calculateDirection() {
		return null;
	};
}
