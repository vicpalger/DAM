import java.util.Arrays;
import java.util.Scanner;

public class R171 {
	public static void main(String[] args) {
		int montañas = 0, construcciones = 0, maxnum = 0 , posicion = 0 ;
		Scanner s = new Scanner(System.in);
		boolean mayor  = true; 
		while (true) {
			construcciones = 0;
			montañas =s.nextInt();
			if (montañas == 0)
				break;
			int[] cordillera = new int[montañas];
			for (int i = 0; i < cordillera.length; i++) {
				cordillera[i] = s.nextInt();
			}
			maxnum = cordillera[0];
			for (int i = 0; i < cordillera.length; i++) {
				if(cordillera[i]> maxnum) {
					maxnum = cordillera[i];
					posicion = i;
				}
			}
			for (int i = 0; i < cordillera.length; i++) {
				if (i <= posicion && i < cordillera.length-1) {
					if (cordillera[1] > cordillera[i+1]) {
						construcciones ++;
					}
				}
			}
			
			System.out.println(construcciones);
		}
		
	}
}
