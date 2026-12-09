import java.util.Scanner;

public class Ej77 {

	public static void main(String[] args) {
		String RESET = "\u001B[0m", NEGRO = "\u001B[30m", ROJO = "\u001B[31m", VERDE = "\u001B[32m",
				AMARILLO = "\u001B[33m", AZUL = "\u001B[34m", MAGENTA = "\u001B[35m", CIAN = "\u001B[36m",
				BLANCO = "\u001B[37m";
		Scanner s = new Scanner(System.in);
		
		int intentos = 8 , opcion = 0;
		String palabra= "";
		System.out.println("Bienvenidos a El Aorcado ");
		System.out.println("\t"+VERDE+"JUGAR - 1"+RESET+"\n\tOpciones - 2"+ROJO+"\n\tSalir - 4 ");
		opcion = s.nextInt();
		Espacio();
	}

	public static void Espacio() {
		for (int i = 0; i < 40; i++) {
			System.out.println(" ");
		}
	}
}
