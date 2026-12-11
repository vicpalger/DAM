import java.util.Scanner;

public class Ej78 {

	public static void main(String[] args) throws InterruptedException {
		Scanner s = new Scanner(System.in);
		int contador = 0 ;
		contador = s.nextInt();
		Exlosibo(contador);

	}

	public static void Exlosibo(int i) throws InterruptedException  {
		for (int j = i; j < 0; j--) {
			if (j!= 0 ) {
				System.out.println("!BOOM!");
			}else {
				System.out.println(j);
			}
			Thread.sleep(1000);
		}
	}

}
