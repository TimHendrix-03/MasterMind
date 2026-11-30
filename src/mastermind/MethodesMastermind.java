package mastermind;
import java.util.Random;
import java.util.Scanner;

public class MethodesMastermind {

	String[] kleurenInvoer = { "Blauw", "Rood", "Geel", "Groen", "Paars", "Oranje" };
	int lengte = 0;
	int win = 0;
	String[] invoer = new String[lengte];
	
	
	
	
	public String[] genereerCode(int x) {
		
		String[] codeVak = new String[x];
		Random rand = new Random();
		for (int i = 0; i < x; i++) {
			codeVak[i] = kleurenInvoer[rand.nextInt(6)];
		}
		return codeVak;
	}
	
	
	
	public int checkLengte(int lengte) {
		Scanner sc = new Scanner(System.in);
		while (lengte <= 0) {
			System.out.print("Hoe lang mag de code zijn");
			System.out.println(", kies een nummer groter dan 0");
			try {
				lengte = sc.nextInt();
			} catch (Exception ex) {
				sc.nextLine();
				lengte = 0;
			}
		}
		sc.close();
		return lengte;
	}
	
	
	
	public void checkInvoer() {
		int onbekendeInvoer=0;
		Scanner sc = new Scanner(System.in);
		while (onbekendeInvoer < kleurenInvoer.length) {
			System.out.println("Kies een kleur");
			invoer[0] = sc.next();
			for (int j = 0; j < kleurenInvoer.length; j++) {
				if (invoer[0].equalsIgnoreCase(kleurenInvoer[j])) {
					onbekendeInvoer = 6;
					j = 6;
				}
			}
			if (onbekendeInvoer != 6) {
				System.out.println("onbekende invoer, probeer opnieuw");
			}
		}
		sc.close();
	}
	
	public void controleerInvoer() {
		
	}
	
	public void checkWin(int win) {
		if (win == 4) {
			System.out.println("Je hebt Gewonnen");
		} else
			System.out.println("Je hebt Verloren");
	}

}