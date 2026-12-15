import java.util.Random;
import java.util.Scanner;

public class Ej82 {

	public static void main(String[] args) {
		int intentos = 0;
		int aciertos = 0;
		Juego(aciertos,intentos);
	}

	public static void Juego(int aciertos , int intentos ) {
		boolean puntos = false;
		int numMaquina = ElijeLaMaquina();
		System.out.println(FrasesMaquina(numMaquina));
		puntos = MonentoJugador(numMaquina);
		if (aciertos != 5 && intentos != 3) {
			if (puntos) {
				System.out.println("Punto para mi");
				aciertos += 1;
				Juego(aciertos , intentos);
			} else {
				intentos += 1;
				System.out.print("Fallo " + intentos + " de  3 ");
				Juego(aciertos, intentos);
			}

		}
	}

	public static boolean MonentoJugador(int maquina) {
		Scanner s = new Scanner(System.in);
		System.out.println("\t a) Que pena que todas esten inventadas");
		System.out.println("\t b) Y eso sin contar a las otras con las que te has citado");
		System.out.println("\t c) Tu olor y tu cara me recuerdan a un queso sin frescor");
		System.out.println("\t d) Eso es porque me parezco mucho a tu hermana");
		System.out.println("\t e) Con tu aliento, seguro que todos fueron asfixiados");
		char letra = s.nextLine().charAt(0);
		return Verificar(maquina, letra);

	}

	public static boolean Verificar(int maquina, char humano) {
		int jugador = TraducirHumano(humano);
		int suma = jugador + maquina;
		if (suma == 5 || suma == 7) {
			return true;
		} else {
			return false;
		}
	}

	public static int TraducirHumano(char respuestaHumana) {
		switch (respuestaHumana) {
		case 'a':
			return 1;
		case 'b':
			return 2;

		case 'c':
			return 3;

		case 'd':
			return 4;

		case 'e':
			return 5;

		default:
			return 0;
		}
	}

	public static String FrasesMaquina(int f) {
		switch (f) {

		case 1:
			return "1- Eres tan repulsivo como una mona marrana";

		case 2:
			return "2- Mis ataques han dejado islas enteras sin poblados";

		case 3:
			return "3- Tu cara haría vomitar hasta el cerdo menos aseado";

		case 4:
			return "4- Mis habilidades con la espada son muy veneradas";

		case 5:
			return "5- Piedad, te lo ruego, no mas insultos por favor";

		default:
			return null;
		}
	}

	public static int ElijeLaMaquina() {
		Random r = new Random();
		int num = (int) (r.nextDouble() * 5 + 1);
		return num;

	}

}
