
public class Ej81 {

	public static void main(String[] args) {
		Dicidir(40);

	}
	private static void Dicidir(int num) {
		if (num > 1) {
			num /= 2;
			System.out.print(num);
			System.out.print(", ");
			Dicidir(num);
		}
		
	}

}
