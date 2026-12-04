import java.util.Scanner;

public class R171 {
	public static void main(String[] args) {
		int montañas = 0, construcciones = 0, numact = 0;
		Scanner s = new Scanner(System.in);
		boolean entra = false; 
		while (true) {
			construcciones = 0;
			montañas = 3; //s.nextInt();
			if (montañas == 0)
				break;
			int[] cordillera = new int[montañas];
			for (int i = 0; i < cordillera.length; i++) {
				cordillera[i] = s.nextInt();
			}
			for (int i = 0; i < cordillera.length; i++) {
				numact = cordillera[i];
				for (int j = 0; j < cordillera.length; j++) {
					if (numact < cordillera[j]){
						numact = cordillera[j];
					}
				}

			}
			
			System.out.println(numact);
		}
		
	}
}
