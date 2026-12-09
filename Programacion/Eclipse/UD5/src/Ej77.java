import java.util.Scanner;

public class Ej77 {
	public static void main(String[] args) {
		String RESET = "\u001B[0m", ROJO = "\u001B[31m", VERDE = "\u001B[32m", JUGADOR_2 = "\u001B[38;2;85;125;170m";
		Scanner s = new Scanner(System.in);
		do {
			int intentos = 8, opcion = 0;
			System.out.println("Bienvenidos a El Aorcado ");
			System.out
					.println("\t" + VERDE + "JUGAR - 1" + RESET + "\n\tOpciones - 2" + ROJO + "\n\tSalir - 4" + RESET);
			opcion = s.nextInt();
			s.nextLine();
			switch (opcion) {
			case 1:
				Jugador1(intentos);
				break;
			case 2:

				break;
			case 3:

				break;

			default:
				break;
			}

		} while (true);
	}

	public static String EscondePalabra(String s) {
		String entrega = "";
		for (int i = 0; i < s.length(); i++) {
			entrega += "*";
		}
		return entrega;
	}

	public static String Jugador1(int i) {
		Scanner s = new Scanner(System.in);
		String JUGADOR_1 = "\u001B[38;2;170;85;85m", RESET = "\u001B[0m";
		String palabra = "", plabraOculta = "";
		System.out.println(JUGADOR_1 + "JUGADOR - 1" + RESET);
		System.out.print("\t Deme la palabra ");
		palabra = s.nextLine();
		palabra = palabra.trim();
		plabraOculta = EscondePalabra(palabra);
		Jugador2(palabra, i, plabraOculta);
		return null;
	}

	public static String Jugador2(String palabra, int i, String palabraOculta) {
		String JUGADOR_2 = "\u001B[38;2;85;125;170m", RESET = "\u001B[0m",VERDE = "\u001B[32m";
		int intentos = 1;
		System.out.println(JUGADOR_2 + "JUGADOR - 2" + RESET);
		Scanner s = new Scanner(System.in);
		while (i >= 0) {
			char letra = ' ';
			System.out.println("Intento numero " + (intentos) + " de " + i);
			System.out.println("Tu Palabra a adivinar es ; " + palabraOculta +VERDE +"\nAdivinar - 0" + RESET);
			System.out.print("Introduzca Letra ;");
			letra = s.nextLine().charAt(0);
			switch (letra) {
			case '0':
				System.out.println("intento");
				break;

			default:
				if (!(CompruebaPerrona(letra, palabra))) {
					intentos ++;
					System.out.println("Esa letra no esta en la palabra ");
				}
				;
				break;
			}

		}
		return null;
	}

	public static boolean CompruebaPerrona(char letra , String palabra ) {
		boolean esta = false;
		for (int i = 0; i < palabra.length(); i++) {
			if (letra == palabra.charAt(i)) {
				System.out.print("Aqui");
			}
		}
		return esta;
	}
}
