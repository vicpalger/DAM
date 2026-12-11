import java.util.Arrays;
import java.util.Scanner;

public class R100 {
	public static void main(String[] args) {
		int numeroOriguinal = 0, numeroInverso = 0 ;
		Scanner s = new Scanner(System.in);
		numeroOriguinal = s.nextInt();
		numeroInverso = SapararNmeros(numeroOriguinal);
		System.out.println(numeroInverso);
		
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
		return Vuelta(numeros);
	}

	public static int Vuelta(int[] num) {
		int numero = 0;
		String letrasnum = "";
		Arrays.sort(num);
		for (int i = 0; i < num.length; i++) {
			letrasnum += String.valueOf(i);
		}
		numero = Integer.parseInt(letrasnum);
		return numero;
	}

}
