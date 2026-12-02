import java.util.Scanner;

public class R417 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int cant = 0;
		String palabra1 = "", palabra2 = "";
		cant = s.nextInt();
		s.nextLine();
		for (int i = 0; i < cant; i++) {
			palabra1 = s.nextLine();
			palabra2 = s.nextLine();
			if (palabra1.contentEquals("Luke")&& palabra2.contentEquals("padre")) {
				System.out.println("TOP SECRET");
			}else {
				System.out.println(palabra1+ ", yo soy tu "+palabra2);
			}
		}
	}

}
