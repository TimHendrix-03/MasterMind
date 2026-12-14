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
	String[] codeVak = new String[lengte];

	private Scanner sc = new Scanner(System.in);

	public void startBericht() {
		System.out.println("welkom bij Mastermind \nhet codebrekerspel");
		System.out.println();
		System.out.println("de kleuren die gebruikt mogen worden zijn:");
		for(String kleur : kleurenInvoer) {
			System.out.println(kleur);
		}
		System.out.println();
	}
	
	public void genereerCode(int x) {
		codeVak = new String[x];
		Random rand = new Random();
		for (int i = 0; i < lengte; i++) {
			codeVak[i] = kleurenInvoer[rand.nextInt(6)];
		}
	}

	public int checkLengte() {
		while (lengte <= 0) {
			System.out.print("Hoe lang mag de code zijn");
			System.out.println(", kies een heel getal tussen 1 & 10");
			try {
				lengte = sc.nextInt();

			} catch (Exception ex) {
				sc.nextLine();
				System.out.println("invoer onbekend, probeer opnieuw");
				lengte = 0;
			}
			if(lengte > 10 || lengte < 0) {
				System.out.println("invoer onbekend, probeer opnieuw");
				lengte =0 ;
			}
		}
		return lengte;
	}

	public int controleerInvoer(int x) {
		String[] invoer = new String[x];
		for (int y = 0; y < lengte; y++) {
			invoer[y] = checkInvoer(x, y);
			if (invoer[y].equalsIgnoreCase(codeVak[y])) {
				invoer[y] = kleurenControle[1];
				win = win + 1;
			} else {
				for (check = 0; check < x; check++) {
					if (invoer[y].equalsIgnoreCase(codeVak[check])) {
						invoer[y] = kleurenControle[0];
						check = x;
					} else {
						if (check == x - 1) {
							invoer[y] = kleurenControle[2];

						}
					}
				}
			}
		}
		System.out.println();
		for (String kleur : invoer) {
			System.out.println(kleur);
		}
		System.out.println();

		MethodesMastermind chk = new MethodesMastermind();
		if (chk.checkWin(win,lengte) == true) {
			return win;
		} else {
			win=0;
		}

		return 0;
	}

	public String checkInvoer(int x, int y) {
		int onbekendeInvoer = 0;
		String[] invoer = new String[x];
		while (onbekendeInvoer < kleurenInvoer.length) {
			System.out.println("Kies een kleur");
			invoer[y] = sc.next();
			for (int j = 0; j < kleurenInvoer.length; j++) {
				if (invoer[y].equalsIgnoreCase(kleurenInvoer[j])) {
					onbekendeInvoer = 6;
					j = 6;
					return invoer[y];
				}
			}
			if (onbekendeInvoer != 6) {
				System.out.println("onbekende invoer, probeer opnieuw");
			}
		}
		return null;

	}

	public boolean checkWin(int x, int y) {
		if (x == y) {
			return true;
		}
		return false;

	}
}