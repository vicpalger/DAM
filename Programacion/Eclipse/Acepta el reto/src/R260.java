import java.util.Scanner;

public class R260 {

	public static void main(String[] args) {
		int veces = 0;
		String frase1 = "", frase2 = "";
		Scanner s = new Scanner(System.in);
		veces = s.nextInt();
		s.nextLine();
		for (int i = 0; i < veces; i++) {
			
			frase1 = s.nextLine();
			frase2 = s.nextLine();
			frase1 = frase1.toLowerCase();
			frase2 = frase2.toLowerCase();

			if (EsAnagrama(frase1, frase2)) {
				System.out.println("SI");
			} else {
				System.out.println("NO");
			}
			;

		}
	}

	public static boolean EsAnagrama(String frase1, String frase2) {
		frase1 =frase1.replaceAll(" ", "");
		frase2 =frase2.replaceAll(" ", "");
		char[] letras_Frase1 = new char[frase1.length()];
		char[] letras_Frase2 = new char[frase2.length()];
		for (int i = 0; i < letras_Frase1.length; i++) {
			if (frase1.charAt(i) == ' ') {
				
			}else {
				letras_Frase1[i] = frase1.charAt(i);		
			}
		}
		for (int i = 0; i < letras_Frase2.length; i++) {
			if (frase2.charAt(i) == ' ') {
				
			}else {
				
				letras_Frase2[i] = frase2.charAt(i);
			}
		}
		return CompararChars(letras_Frase1, letras_Frase2);
	}

	public static boolean CompararChars(char[] fraseChar1, char[] fraseChar2) {
		for (int i = 0; i < fraseChar1.length; i++) {
			char letra = fraseChar1[i];
			for (int j = 0; j < fraseChar2.length; j++) {
				if (letra == fraseChar2[j]) {
					fraseChar2[j] = '0';
					break;
				}
			}
		}
		boolean bien = true;
		for (int j = 0; j < fraseChar2.length; j++) {
			if (fraseChar2[j] != '0') {
				bien = false;
			}
		}
		return bien;
	}
}
