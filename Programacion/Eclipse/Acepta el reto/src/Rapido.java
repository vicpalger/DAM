import java.util.Scanner;

public class Rapido {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int cant = 0;
		String nombre = "";
		
		cant = s.nextInt();
		s.nextLine();
		for (int i = 0; i < cant; i++) {
			nombre = s.nextLine();
			String[] P = nombre.split(" ");
			System.out.println("Hola, " + P[1] + ".");
		}
	}
}
