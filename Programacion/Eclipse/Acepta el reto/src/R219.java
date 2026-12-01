import java.util.Scanner;

public class R219 {

	public static void main(String[] args) {
		int cant = 0 , digi = 0, pares = 0 , nums = 0  ;
		Scanner s= new Scanner(System.in);
		cant = s.nextInt();
		String p = "";
		for (int i = 0; i < cant; i++) {
			digi = s.nextInt();
			nums = s.nextInt();
			for (int j = 0; j < digi; j++) {
				if (nums%2 == 0) {
					pares ++;
				}
				s.nextInt();
			
			}
			System.out.println(pares);
		}

	}

}
