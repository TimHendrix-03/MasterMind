package mastermind;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int x = 4;
//		int win = 4;
//		
//		String[] codeVak = new String[x];
//		int lengte = 0;
//		
//		MethodesMastermind gen = new MethodesMastermind();
//		codeVak = gen.genereerCode(x);
//		System.out.println(codeVak[0]);
//		System.out.println(codeVak[1]);
//		System.out.println(codeVak[2]);
//		System.out.println(codeVak[3]);
//		
//		
//		MethodesMastermind check = new MethodesMastermind();
//		lengte = check.checkLengte();
//		System.out.println(lengte);
//		
//		check.checkWin(win);
		
		MethodesMastermind check = new MethodesMastermind();
//		check.checkInvoer();	
		check.controleerInvoer(1);
		
	}

}
