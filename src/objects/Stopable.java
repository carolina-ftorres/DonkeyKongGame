package objects;

public interface Stopable {
	
	public default boolean stops() {
		return true;
	}
	
	public default boolean canClimb() {
		return false;
	}
	
}
