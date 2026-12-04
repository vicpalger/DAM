
import java.util.Random;
import java.util.Scanner;

public class Locuras1 {

	public static void main(String[] args) {
		int fila = 0, colum = 0;
		Scanner s = new Scanner(System.in);
		// Preguntas de la matriz
		do {
			System.out.println("Dimensiones de la matriz");
			System.out.print("Filas:");
			fila = s.nextInt();
			System.out.print("Clumnas:");
			colum = s.nextInt();
			if (fila != colum) {
				System.out.println("\u001B[31mNumeros no validos\u001B[0m");
				System.out.println("\u001B[33m !Los numeros deven de coincidir! \u001B[0m");
			}
		} while (fila != colum);
		int[][] matiz1 = new int[fila][fila];
		int[][] matiz2 = new int[fila][fila];
		int[][] sumas = new int[fila][fila];

		matiz1 = rellearMatriz(matiz1).clone();
		System.out.println("Matriz1:");
		pintarMatriz(matiz1);

		matiz2 = rellearMatriz(matiz2).clone();
		System.out.println("Matriz2:");
		pintarMatriz(matiz2);

		for (int i = 0; i < sumas.length; i++) {
			for (int j = 0; j < sumas[0].length; j++) {
				sumas[i][j] = matiz1[i][j] + matiz2[i][j];
			}
		}
		System.out.println("Suma:");
		for (int i = 0; i < matiz1.length; i++) {
			for (int j = 0; j < matiz1[i].length; j++) {
				System.out.printf("%5d", matiz1[i][j]);
			}

			System.out.print(i == matiz1.length / 2 ? "  +  " : "     ");

			for (int j = 0; j < matiz2[i].length; j++) {
				System.out.printf("%5d", matiz2[i][j]);
			}

			System.out.print(i == matiz1.length / 2 ? "  =  " : "     ");

			for (int j = 0; j < matiz1[i].length; j++) {
				System.out.printf("%5d", matiz1[i][j] + matiz2[i][j]);
			}

			System.out.println();
		}

	}

	private static int[][] rellearMatriz(int[][] matriz) {
		Random R = new Random();
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				matriz[i][j] = (int) (R.nextDouble() * 100);
			}
		}
		return matriz;
	}

	private static void pintarMatriz(int[][] matriz) {
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				System.out.printf("%5d", matriz[i][j]);
			}
			System.out.println();
		}
	}

}
