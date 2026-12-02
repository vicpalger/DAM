import java.util.Scanner;

public class R363 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		do {
			int calorias = 0, comilonas = 0, total = 0, entrenos = 0;
			calorias = s.nextInt();
			if (calorias == 0) {
				break;
			}
			comilonas = s.nextInt();
			for (int i = 0; i < comilonas; i++) {
				total += s.nextInt();
			}
			while (total >= 1) {
				total -= calorias;
				entrenos += 1;

			}
			System.out.println(entrenos);
		} while (true);

	}

}
