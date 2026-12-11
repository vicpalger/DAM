import java.util.Scanner;

public class Ej78 {

	public static void main(String[] args) throws InterruptedException {
		Scanner s = new Scanner(System.in);
		int contador = 0 ;
		contador = s.nextInt();
		Exlosibo(contador);

	}

	public static void Exlosibo(int i) throws InterruptedException {
		if (i == 0) {
			Thread.sleep(1000);
			System.out.println("!BOOM!");
		}else {
			Thread.sleep(1000);
			System.out.println(i);
			i--;
			Exlosibo(i);
		}
	}

}
