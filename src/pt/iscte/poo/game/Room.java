package pt.iscte.poo.game;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import objects.Alberto;
import objects.Bat;
import objects.Beef;
import objects.Blocker;
import objects.Bomb;
import objects.Boss;
import objects.Changeable;
import objects.Door;
import objects.Flag;
import objects.Floor;
import objects.Item;
import objects.Joaquina;
import objects.Kong;
import objects.Lader;
import objects.Manel;
import objects.Movable;
import objects.Stopable;
import objects.Character;
import objects.Sword;
import objects.Throws;
import objects.Trap;
import objects.Villain;
import objects.Hero;
import objects.Wall;
import objects.HiddenTrap;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.gui.ImageTile;
import pt.iscte.poo.utils.Point2D;

public class Room {
	
	//private Point2D heroStartingPosition = new Point2D(1, 1);
	private Hero hero;
	private int heroType;
	private boolean isLastLevel;
	private List<ImageTile> objects = new ArrayList();
//	private List<Item> itens = new ArrayList<>();
//	private List<Villain> villains = new ArrayList<>();
//	private List<Blocker> blockers =  new ArrayList<>();
//	private List<ImageTile> background =  new ArrayList<>(); //mudar nome

	
	public Room(File file,double difficultie,int tick) throws FileNotFoundException {
		String firstLine = "";
			Scanner scan = new Scanner(file);
			isLastLevel = false;
			String line = scan.nextLine();
			if(line.charAt(0) != '#') {
				isLastLevel=true;
				firstLine=line;
			}
			for(int j=0; j<10 ;j++) {
				if(isLastLevel && j==0) line=firstLine;
				else line = scan.nextLine();
				for(int i=0;i<line.length();i++) {
					char c = line.charAt(i);
					if(c!='W') {
						addObject(new Floor(new Point2D(i,j))); //acrescentar
					}
					switch(c) {
						case 'W':
							addObject(new Wall(new Point2D(i,j)));
							break;
						case 'S':
							addObject(new Lader(new Point2D(i,j)));
							break;
						case 't':
							addObject(new Trap(new Point2D(i,j)));
							break;
						case 'm':
							addObject(new Beef(new Point2D(i, j),tick));
					        break;
						case 'h':
							addObject(new HiddenTrap(new Point2D(i, j)));
					        break;
					    case 's':
					    	addObject(new Sword(new Point2D(i, j)));
					        break;
					    case 'G':
					    	addObject(new Kong(new Point2D(i, j), difficultie ));
					        break;
					    case 'B':
					    	addObject(new Bat(new Point2D(i, j)));
					        break;
					    case 'b':
					    	addObject(new Bomb(new Point2D(i, j)));
					        break;    
					    case '0':
					    	addObject(new Door(new Point2D(i, j)));
					        break;
					    case 'P':
					    	addObject(new Flag(new Point2D(i, j)));
					        break;
					    case 'H': 
					    	hero = new Manel(new Point2D(i,j));
					    	heroType = 2;
					    	ImageGUI.getInstance().addImage(hero);
							break;
					}
						
					
				}
			}
			
			scan.close();
	}
	
	
	public boolean isLastLevel() {
		return isLastLevel;
	}

	
	
	public List<ImageTile> getObjects() {
		return objects;
	}


	public void addObject(ImageTile tile) {
		objects.add(tile);
		ImageGUI.getInstance().addImage(tile);
	}
	
	public void removeObject(ImageTile tile) {
		ImageGUI.getInstance().removeImage(tile);
		objects.remove(tile);
	}
	
	public void removeObjects(List<ImageTile> toRemove) {
		for(ImageTile obj: toRemove) {
				this.removeObject(obj);	
			}
	}
	
	private void addObjects(List<ImageTile> toAdd) {
		for(ImageTile obj: toAdd) {
			this.addObject(obj);	
		}
	}


	
	
	public List<Stopable> getStopables(Point2D point) {
		List<Stopable> stopables = new ArrayList<>();
		for(ImageTile obj : objects)
			if(obj.getPosition().equals(point) && obj instanceof Stopable)
				stopables.add((Stopable) obj);
		if(hero.getPosition().equals(point)) stopables.add(hero);
		return stopables;
	}
	
	public List<Item> getItems(Point2D point) { //sao os power-ups apenas espada e beef
		List<Item> itensPosicao = new ArrayList<>();
		for(ImageTile obj : objects) {
			if(obj.getPosition().equals(point) && obj instanceof Item) 
				itensPosicao.add((Item) obj); // todos os items
		}
		return itensPosicao;
	}
	
	public void updateItems(int tick) {
		List<ImageTile> toRemove = new ArrayList<>();
		for(ImageTile obj : objects) {
			if(obj instanceof Item) {
				if(obj instanceof Movable) {
					((Movable) obj).move(((Movable) obj).calculateDirection());								
						if((((Movable) obj).falls() && !Item.isWithinBounds(obj.getPosition())) || obj.getPosition().equals(getHero().getPosition()))
							toRemove.add(obj);
				}
				if(obj instanceof Changeable && ((Changeable) obj).getTimeToChange() == tick) {
					((Changeable) obj).change();
					if((((Changeable) obj).toRemove() !=null)) {
						System.out.println((((Changeable) obj).toRemove()));
						toRemove.addAll(((Changeable) obj).toRemove());
					}
						
				}
				
			}
		}
		removeObjects(toRemove);
	}

	
	
	
	public List<Villain> listBossSorted(){
		List<Villain> bosses = new ArrayList<>();
		for(ImageTile obj : objects) {
			if(obj instanceof Boss ) //se é boss é inerentemente um villain
				bosses.add((Villain) obj);
		}
		bosses.sort((v1,v2) -> v1.getPosition().distanceTo(hero.getPosition()) - v2.getPosition().distanceTo(hero.getPosition()));
		return bosses;
	}
	
	public void updateVillains(int thick,int intervalo) {
		List<ImageTile> toRemove = new ArrayList<>();
		List<ImageTile> toAdd = new ArrayList<>();
		for(ImageTile obj : objects) {
			int ind = 1;
			if(obj instanceof Villain) {
				((Villain) obj).move(((Villain) obj).calculateDirection());	
				if(((Character) obj).getLife()<=0) toRemove.add( obj);
				if( obj instanceof Throws) toAdd.addAll(((Throws) obj).drops(thick,intervalo,ind++));
			}
		}
		removeObjects(toRemove);
		addObjects(toAdd);
	}
	
	
	

	public String nearBossLife() {
		String life="";
		if(listBossSorted().isEmpty()) return life;
		if(listBossSorted().get(0).getPosition().distanceTo(hero.getPosition())<=3)
			life += "Vida do Kong:" + listBossSorted().get(0).getLife();
		return life;
	}
	
	public Character getCharacter(Point2D point) {
		for(ImageTile obj : objects) {
			if(obj instanceof Character && obj.getPosition().equals(point))
					return  (Character) obj;
		}
		if(hero.getPosition().equals(point))
				return  hero;
		return null;
	}

	
	public Hero getHero() {
		return hero;
	}
	
	public int getHeroType() {
		return heroType;
	}

	public void changeHero(int heroType) {
		ImageGUI.getInstance().removeImage(this.hero);
		if(heroType==1) {
			this.hero = new Joaquina(this.hero.getPosition());
			this.heroType=heroType;
		}
		else if(heroType==3) {
			this.hero = new Alberto(this.hero.getPosition());
			this.heroType=heroType;
		}
		ImageGUI.getInstance().addImage(this.hero);
	}
	

	public Door getDoor() {
		for( ImageTile obj : objects )
			if ( obj instanceof Door)
				return (Door) obj;
		return null;
	}
	
	public void openDoor() {
		Door door = getDoor();
		if ( door == null ) return;
		door.openDoor();
	}
	
	
}