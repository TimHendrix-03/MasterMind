package mastermind;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = 4;
		
		String[] codeVak = new String[x];
		int lengte = 0;
		
		MethodesMastermind gen = new MethodesMastermind();
		codeVak = gen.GenereerCode(x);
		
		
		
		MethodesMastermind check = new MethodesMastermind();
		lengte = check.CheckLengte(lengte);
		System.out.println(lengte);
		
		check.CheckWin(4);
		
		check.CheckInvoer();
		
		
		
	}

}
