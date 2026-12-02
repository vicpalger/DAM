import java.util.Scanner;

public class Ej74 {

	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
		convierteEnPalabras(s.nextLine());

	}

	public static void convierteEnPalabras(String n) {
		String nums = "";
		for (int i = 0; i < n.length(); i++) {
			switch (n.charAt(i)) {
			case '1':
			    nums += "uno";
			    break;
			case '2':
			    nums += "dos";
			    break;
			case '3':
			    nums += "tres";
			    break;
			case '4':
			    nums += "cuatro";
			    break;
			case '5':
			    nums += "cinco";
			    break;
			case '6':
			    nums += "seis";
			    break;
			case '7':
			    nums += "siete";
			    break;
			case '8':
			    nums += "ocho";
			    break;
			case '9':
			    nums += "nueve";
			    break;
			default:
				break;
			}
			if (i != n.length()-1) {
				num += ", "
			}
		}

	}
}
