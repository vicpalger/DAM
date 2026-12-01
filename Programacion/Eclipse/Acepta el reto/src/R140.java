import java.util.Scanner;

public class R140 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		String num = "";
		int suma = 0 ;
		do {
			num = s.nextLine();
			if (Integer.valueOf(num)< 0) {
				break;
			}
			for (int i = 0; i < num.length(); i++) {
				suma += num.charAt(i) - '0';
			}
			System.out.println(suma);
			suma = 0;
			
		} while (true);

	}

}
