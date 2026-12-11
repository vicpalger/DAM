import java.util.Scanner;

public class Ej79 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int num = 0 ;
		num = s.nextInt();
		Binario(num);

	}

	private static void Binario(int num) {
		if (num/2 <= 0 ) {
		} else {
			num /=2 ;
			System.out.println(num%2);
			Binario(num);
			
		}
		
	}

}
