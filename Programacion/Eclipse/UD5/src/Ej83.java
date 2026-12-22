import java.util.Scanner;

public class Ej83 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		do {
			int opcion = 0, a = 0, b = 0, c = 0;
			boolean sigue = true;
			double result = 0;
			System.out.println("1-Cuadrado\n2-Circulo\n3-Rectangulo/Paralelogramo\n4-Triangulo\n5-Trapecio\n9-Salir");
			opcion = s.nextInt();
			switch (opcion) {
			case 1:
				System.out.println("Dame el tamaño de uno de sus lados");
				a = s.nextInt();
				result = Area(a, opcion);
				break;
			case 2:
				System.out.println("Dame el radio");
				a = s.nextInt();
				result = Area(a, opcion);
				break;
			case 3:
				System.out.println("Dame el tamaño de su base");
				b = s.nextInt();
				System.out.println("Dame el tamaño de su altura");
				a = s.nextInt();
				result = Area(a, b, opcion);
				break;
			case 4:
				System.out.println("Dame el tamaño de su base");
				b = s.nextInt();
				System.out.println("Dame el tamaño de su altura");
				a = s.nextInt();
				result = Area(a, b, opcion);
				break;
			case 5:
				System.out.println("Dame el tamaño de su base Larga");
				b = s.nextInt();
				System.out.println("Dame el tamaño de su base corta");
				c = s.nextInt();
				System.out.println("Dame el tamaño de su altura");
				a = s.nextInt();
				result = Area(a, b, opcion);
				break;
			case 9: sigue = false; break;
			default:
				System.out.println("Esa no es una opcion");
				break;
			}
			System.out.println(result);
			if (!(sigue)) {
				break;
			}
		} while (true);
	}

// Cuadrado
	public static double Area(int a, int tipe) {
		if (tipe == 1) {
			return a * a;
		}else if (tipe == 2) {
			return (a*a)*3.14;
		}else {
			return (Double) null;
		}
		
	}

// Trianguo/Rectangulo/Paralelogramo
	public static double Area(int a, int b, int tipe) {
		if (tipe == 4) {
			return a * b / 2;
		} else if (tipe == 3) {
			return a * b;
		} else {
			return (Double) null;
		}
	}

// Trapecio
	public static double Area(int a, int b, int c, int tipe) {
		return a * ((b + c) / 2);
	}
}
