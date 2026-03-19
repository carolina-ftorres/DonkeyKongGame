package pt.iscte.poo.game;

import java.util.Scanner;

import pt.iscte.poo.gui.ImageGUI;

public class Main {

	public static void main(String[] args) {
		int hero = intro();
		ImageGUI gui = ImageGUI.getInstance();
		GameEngine engine = GameEngine.getInstance();
		GameEngine.getInstance().setHero(hero);
		gui.setStatusMessage("Good luck!");
		gui.registerObserver(engine);
		gui.go();
	}
	
	public static int intro() {
		System.out.println("\033[0;1m" + "BEM-VINDO AO JOGO DONKEY-KONG" + "\033[0m");
		System.out.println("versão Bianca&Carol ;)");
		System.out.println("Escolhe a tua pesrsonagem:");
		System.out.println("1 - Joaquina, uma mulher que faz tudo melhor que o manel --> modo Fácil");
		System.out.println("2 - Manel, um homem normal com desejo de grandeza --> modo Normal");
		System.out.println("3 - Alberto, um esqueleto ligeiramente partido --> modo Difícil");
		Scanner scan = new Scanner(System.in);
		int hero = scan.nextInt();
		scan.close();
		if(hero!= 1 && hero!=3) hero = 2;
		return hero;
	}
	
}
