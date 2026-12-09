import java.util.Scanner;

public class Ej77 {
	public static void main(String[] args) {
		String RESET = "\u001B[0m", ROJO = "\u001B[31m", VERDE = "\u001B[32m", JUGADOR_2 = "\u001B[38;2;85;125;170m",AMARILLO = "\u001B[33m";
		Scanner s = new Scanner(System.in);
		int intentos = 8, opcion = 0;
		boolean jugando = true;
		do {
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
				intentos= Canbios();
				break;
			case 4:
				jugando = false;
				break;

			default:
				System.out.println(AMARILLO+"!Esa no es una opcion posible !"+RESET);
				break;
			}

		} while (jugando);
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
		String JUGADOR_2 = "\u001B[38;2;85;125;170m", RESET = "\u001B[0m",VERDE = "\u001B[32m" , ROJO = "\u001B[31m",palabraIntento = "";
		int intentos = 1;
		System.out.println(JUGADOR_2 + "JUGADOR - 2" + RESET);
		Scanner s = new Scanner(System.in);
		while (intentos != i ) {
			char letra = ' ';
			System.out.println("Intento numero " + (intentos) + " de " + i);
			System.out.println("Tu Palabra a adivinar es ; " + palabraOculta +VERDE +"\nAdivinar - 0" + RESET);
			System.out.print("Introduzca Letra ;");
			letra = s.nextLine().charAt(0);
			switch (letra) {
			case '0':
				System.out.println("Vamos a intentar adivinarla ");
				palabraIntento = s.nextLine();
				if (palabraIntento.equalsIgnoreCase(palabra)) {
					intentos = i;
					System.out.println(VERDE+"!GANASTE BIEN!"+RESET);
				}else {
					System.out.println(ROJO+"!Lo Sentimos No Es Esa Palabra!"+RESET);
				}
				break;

			default:
				if (!(CompruebaPerrona(letra, palabra))) {
					intentos ++;
					System.out.println("Esa letra no esta en la palabra ");
				}else {
					palabraOculta = RenuevaPalabra(palabraOculta,letra, palabra);
				}
				;
				break;
			}
			if (intentos == i ){
				System.out.println(ROJO+"Lo sentimos no as adivinado la palabra\n"+RESET+"La palabra era "+palabra);
			}
		}
		return null;
	}
	public static boolean CompruebaPerrona(char letra , String palabra ) {
		boolean esta = false;
		for (int i = 0; i < palabra.length(); i++) {
			if (letra == palabra.charAt(i)) {
				esta = true;
				System.out.print("Aqui");
			}
		}
		return esta;
	}
	private static String RenuevaPalabra (String s, char letra, String palabra) {
		String nueva = "";
		for (int i = 0; i < palabra.length(); i++) {
			if (s.charAt(i)== '*' && letra == palabra.charAt(i)) {
				nueva += letra;
			}else if (s.charAt(i) == '*') {
				nueva += "*";
			}else {
				nueva+=palabra.charAt(i);
			}
		}
		return nueva;
		
	}
	public static int Canbios() {
		Scanner s = new Scanner(System.in);
		int intentosNuevos = 0 ;
		System.out.println("Introduzca numero de intentos;");
		intentosNuevos = s.nextInt();
		return intentosNuevos;
		
	}
	
		
	}
	

