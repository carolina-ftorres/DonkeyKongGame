package objects;

import java.util.List;

import pt.iscte.poo.gui.ImageTile;

public interface Changeable {
	 
	public int getTimeToChange();
	public void change();
	public default List<ImageTile> toRemove(){
		return  null;
	}
	
}
