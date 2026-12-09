import java.util.Scanner;

public class EJ76 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		String num = "";
		int cant = 0 ;
		System.out.print("Numero:");
		num = s.nextLine();
		for (int i = 0; i < num.length(); i++) {
			cant = num.charAt(i)-48;
			for (int j = 0; j < cant; j++) {
				System.out.print("|");
			}
			System.out.print(" . ");
		}
	}
}
