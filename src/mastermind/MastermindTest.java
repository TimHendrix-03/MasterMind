package mastermind;
import java.util.Scanner;


public class MastermindTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodesMastermind chk = new MethodesMastermind();
		Scanner sc = new Scanner(System.in);
		
		// tellers
		int ronde = 0;
		int lengte = chk.checkLengte(); //belangrijk
		
		//arrays

		String[] invoer = new String[lengte];
		String[] codeVak = new String[invoer.length];

		
		MethodesMastermind gen = new MethodesMastermind();
		codeVak = gen.genereerCode(lengte);
		for (int rij = 0; rij <= 9; rij++) {
			int win = 0;
			System.out.print("rij ");
			System.out.println(rij + 1);
			for (ronde = 0; ronde < invoer.length; ronde++) {
				chk.checkInvoer();
				chk.controleerInvoer(ronde);
				if(chk.checkWin()==true) {
					rij=10;
				}
			}
		}
		
		
		sc.close();
	}

}
