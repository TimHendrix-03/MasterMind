package mastermind;

import java.util.Scanner;

public class MastermindTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodesMastermind chk = new MethodesMastermind();
		Scanner sc = new Scanner(System.in);

		int lengte = chk.checkLengte();

		chk.genereerCode(lengte);
		for (int rij = 0; rij <= 9; rij++) {
			System.out.print("rij ");
			System.out.println(rij + 1);

			int win =chk.controleerInvoer(lengte);
			if (chk.checkWin(win)==true) {
				rij = 10;
				System.out.println("Je hebt Gewonnen");
			}

		}

		sc.close();
	}
}
