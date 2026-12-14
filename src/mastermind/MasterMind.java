package mastermind;

import java.util.Scanner;

public class MasterMind {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodesMastermind chk = new MethodesMastermind();
		Scanner sc = new Scanner(System.in);
		chk.startBericht();
		int lengte = chk.checkLengte();

		
		chk.genereerCode(lengte);
		for (int rij = 0; rij <= 9; rij++) {
			System.out.print("rij ");
			System.out.println(rij + 1);

			int win =chk.controleerInvoer(lengte);
			if (chk.checkWin(win, lengte)==true) {
				rij = 10;
				System.out.println("Je hebt Gewonnen");
			}
			else if(rij ==9){
				System.out.println("Je hebt Verloren");
			}
			
		}

		sc.close();
	}
}