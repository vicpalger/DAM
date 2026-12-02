import java.util.Scanner;

public class Ej73 {
	public static void main(String[] args) {
		String palabra = "";
		Scanner s = new Scanner(System.in);
		palabra = s.nextLine();
		imprimeCajaTexto(palabra);
	}

	public static void imprimeCajaTexto(String s) {
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < s.length()+4; j++) {
				if (i == 0 || i == 4) {
					System.out.print("*");
				}else if (j==0 || j == s.length()+3) {
					System.out.print("*");
				}else if(i == 2 && j == 2){
					System.out.print(s);
					j += s.length()-1;
				}else {
					System.out.print(" ");
				}

			}
			System.out.println("");
		}
	}
}
