import java.util.Arrays;
import java.util.Scanner;

public class R100 {
	public static void main(String[] args) {
		int veces = 0;
		Scanner s = new Scanner(System.in);
		veces = s.nextInt();
		for (int i = 0; i < veces; i++) {
			int cont = 0, numeroInverso = 0;
			numeroInverso = s.nextInt();
			while (numeroInverso != 6174) {
				numeroInverso = SapararNmeros(numeroInverso);
				cont++;
				if (cont > 8) {
					System.out.println(8);
					break;
				}
			}
			if (cont < 8) {
				System.out.println(cont);
			}
		}
	}

	public static int SapararNmeros(int num) {
		int largo = String.valueOf(Math.abs(num)).length();
		int cont = 0;
		int[] numeros = new int[largo];
		while (num > 0) {
			int diguito = num % 10;
			numeros[cont] = diguito;
			num /= 10;
			cont++;
		}
		return numeroInverso(numeros) - numeroOrdenado(numeros);
	}

	public static int numeroOrdenado(int[] num) {
		int numero = 0;
		String letrasnum = "";
		Arrays.sort(num);
		for (int i = 0; i < num.length; i++) {
			letrasnum += String.valueOf(num[i]);
		}
		numero = Integer.parseInt(letrasnum);
		return numero;
	}

	public static int numeroInverso(int[] num) {
		int numero = 0;
		String letrasnum = "";
		Arrays.sort(num);
		for (int i = num.length - 1; i > -1; i--) {
			letrasnum += String.valueOf(num[i]);
		}
		if (letrasnum.length() < 4) {
			for (int i = letrasnum.length(); i < 4; i++) {
				letrasnum += 0;
			}
		}
		numero = Integer.parseInt(letrasnum);

		return numero;
	}

}
