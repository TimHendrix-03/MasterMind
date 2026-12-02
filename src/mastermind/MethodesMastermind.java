package mastermind;

import java.util.Random;
import java.util.Scanner;

public class MethodesMastermind {
	int ronde = 0;
	int win = 0;
	int check = 0;
	int lengte = 0;
	int rij = 0;
	
	String[] kleurenControle = { "Wit", "Zwart", "Leeg" };
	String[] kleurenInvoer = { "Blauw", "Rood", "Geel", "Groen", "Paars", "Oranje" };
	String invoer;
	String[] codeVak = {"Rood", "Geel", "Groen", "Blauw"};
	
	private Scanner sc = new Scanner(System.in);


	public String[] genereerCode(int x) {

		String[] codeVak = new String[x];
		Random rand = new Random();
		for (int i = 0; i < x; i++) {
			codeVak[i] = kleurenInvoer[rand.nextInt(6)];
		}
		return codeVak;
	}

	public int checkLengte() {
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
		return lengte;
	}

	public void checkInvoer() {
		int onbekendeInvoer = 0;
		while (onbekendeInvoer < kleurenInvoer.length) {
			System.out.println("Kies een kleur");
			invoer = sc.next();
			for (int j = 0; j < kleurenInvoer.length; j++) {
				if (invoer.equalsIgnoreCase(kleurenInvoer[j])) {
					onbekendeInvoer = 6;
					j = 6;
				}
			}
			if (onbekendeInvoer != 6) {
				System.out.println("onbekende invoer, probeer opnieuw");
			}
		}
	}

	public void controleerInvoer(int x) {
		if (invoer.equalsIgnoreCase(codeVak[x])) {
			System.out.println(kleurenControle[1]);
			win = win + 1;
		} else {
			for (check = 0; check < lengte; check++) {
				if (invoer.equalsIgnoreCase(codeVak[check])) {
					System.out.println(kleurenControle[0]);
					check = 4;
				} else {
					if (check == lengte - 1) {
						System.out.println(kleurenControle[2]);
						MethodesMastermind chk = new MethodesMastermind();
						chk.checkWin();
					}
				}
			}
		}
	}

	public boolean checkWin() {
		if (win != 4 && rij ==10) {
			System.out.println("Je hebt Verloren");
		} else if(win == 4) {
			System.out.println("Je hebt Gewonnen");
			return true;
		}
		return false;
		
			
	}
}