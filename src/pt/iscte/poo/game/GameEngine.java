package pt.iscte.poo.game;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Scanner;

import objects.Item;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;

public class GameEngine implements Observer {
	
	private static GameEngine instance;
	private Room currentRoom ;
	private int currentLevel;
	private int numLevels;
	private int lastTickProcessed = 0;
	
	private GameEngine(String diretorio) {
		File dir = new File(diretorio);
		if(!dir.isDirectory()) throw new IllegalArgumentException("e");
		ImageGUI.getInstance().update();
		currentLevel=0;
		numLevels = dir.listFiles().length;
		String nomeFile = "rooms/room"+currentLevel+".txt";
		try {
			currentRoom = new Room(new File(nomeFile),(numLevels - currentLevel)/(double) numLevels,getCurrentTick()); //so vai ate 0.333
		}catch (FileNotFoundException e){
			 nomeFile = askForFile();
			try{
				currentRoom = new Room(new File(nomeFile),(numLevels - currentLevel)/(double) numLevels,getCurrentTick()); //so vai ate 0.333
			}catch (FileNotFoundException f){
				System.err.println("Erro ficheiro inserido não inserido");
			}
		}
		
		
	}
	
	public void changeToLevel(int level,boolean keepHero) {
		currentLevel = level;
		int[] atributes = {currentRoom.getHero().getChances(),currentRoom.getHero().getDamage(),currentRoom.getHero().getLife()};
		List<Item> backpack = currentRoom.getHero().getBackpack();
		int heroType = currentRoom.getHeroType();
		ImageGUI.getInstance().clearImages();
		String nomeFile = "rooms/room"+currentLevel+".txt";
		try {
			currentRoom = new Room(new File(nomeFile),(numLevels - currentLevel)/(double) numLevels,getCurrentTick()); //so vai ate 0.333
		}catch (FileNotFoundException e){
			nomeFile = askForFile();
			try{
				currentRoom = new Room(new File(nomeFile),(numLevels - currentLevel)/(double) numLevels,getCurrentTick()); //so vai ate 0.333
			}catch (FileNotFoundException f){
				System.err.println("Erro ficheiro inserido não inserido");
			}
		}
		
		currentRoom.changeHero(heroType);
		if(keepHero) {
			currentRoom.getHero().setAtributes(atributes);
			currentRoom.getHero().setBackpack(backpack);
		}

	}
	
	public void lose(int heroType) {
		currentRoom.getHero().decreaseChances();
		if(currentRoom.getHero().getChances() == 0) {
			changeToLevel(0, false);
		}else {
			currentRoom.getHero().restart();
		}
	}
	
	public void win() {
		if(!currentRoom.isLastLevel()) {
			changeToLevel(++currentLevel, true);
		}else {
			end();
		}
	}
	
	public void end() {
		ImageGUI.getInstance().dispose();
	}
	
	public int numLevels (){
		return numLevels;
	}

	public int getCurrentLevel() {
		return currentLevel;
	}

	public void setHero(int hero) {
		currentRoom.changeHero(hero);
	}
	
	public static GameEngine getInstance() {
		if(instance == null)
			instance = new GameEngine("rooms");
		return instance;
	}

	@Override
	public void update(Observed source) {
		
		if (ImageGUI.getInstance().wasKeyPressed()) {
			int k = ImageGUI.getInstance().keyPressed();
//			System.out.println("Keypressed " + k);
			if (Direction.isDirection(k)) {
				//System.out.println("Direction! ");
				currentRoom.getHero().move(Direction.directionFor(k));
			}else {
				currentRoom.getHero().placeItemFromBackPack(k,getCurrentTick());
			}
			
		}
		int t = ImageGUI.getInstance().getTicks();
		while (lastTickProcessed < t) {
			processTick();
		}
		ImageGUI.getInstance().update();
	}

	private void processTick() {
		//System.out.println("Tic Tac : " + lastTickProcessed);
		if(currentRoom.getHero().getLife() <= 0) lose(currentRoom.getHeroType());
		if(currentRoom.getHero().isFalling(currentRoom.getHero()))
			currentRoom.getHero().fall();
		currentRoom.getHero().belowTrap();
		currentRoom.updateItems(lastTickProcessed);
		currentRoom.updateVillains(lastTickProcessed,(int)(6/(currentLevel+1)));
		if(currentRoom.listBossSorted().isEmpty()) currentRoom.openDoor();
		lastTickProcessed++;
		ImageGUI.getInstance().setStatusMessage("Chances: " + currentRoom.getHero().getChances() + "  Life: " + currentRoom.getHero().getLife()
				+ "  " + "Damage: " + currentRoom.getHero().getDamage()+ "    " +
				currentRoom.nearBossLife());
	}

	public Room getCurrentRoom() {
		return currentRoom;
	}
	
	public int getCurrentTick() {
		return lastTickProcessed;
	}
	
	public String askForFile() {
		System.out.println("Por favor indique qual o ficheiro de jogo para o próximo nível");
		Scanner scan = new Scanner(System.in);
		String fileName = scan.nextLine();
		scan.close();
		return fileName;
	}
	


}
