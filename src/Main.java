import java.util.Arrays;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) { // ma -> autocomplete mi genera tutto il metodo
//		System.out.println("CIAO"); // sout -> autocomplete mi scrive il codice per System.out.println();

		System.out.println("****************************** TIPI PRIMITIVI *********************************** ");

		boolean a = true;

//		a = 100; <-- Non si può fare!

		byte numIntMoltoPiccolo = 100;
		short numIntPiccolo = 1000;
		int numInt = 100000;
		long numIntGrande = 100000000;

		numIntGrande = numIntMoltoPiccolo; // CASTING IMPLICITO. Viene fatta una conversione automatica da Java senza problemi perché il contenuto
		// piccolo può stare tranquillamente nella scatola grande
		System.out.println(numIntGrande);

		numIntMoltoPiccolo = (byte) numInt; // Di default non posso inserire un contenuto grande in una scatola piccola
		// (byte) è un'operazione di CASTING ESPLICITO. Cioè siamo noi a forzare una conversione da un tipo ad un altro. In molti casi ci sarà utile
		// questa tecnica, però in altri può portare a problemi
		System.out.println(numIntMoltoPiccolo);

		double decimale = numIntGrande;
		System.out.println(decimale);

		// float numDecimale = 10.5f;
		final double altroNumDecimale = 10.5; // Sebbene i double occupino il doppio dello spazio, i processori moderni sono più efficienti nel fare
		// i calcoli con i double. Quindi utilizzeremo SEMPRE I DOUBLE
		// altroNumDecimale = 200;

		int altroNumIntero = (int) altroNumDecimale;
		System.out.println(altroNumIntero);


		char singleChar = 'A'; // Con APICI SINGOLI dichiaro i singoli caratteri

		System.out.println("********************************* STRINGHE ********************************************");
		String text = "Hello world"; // Le stringhe devono avere gli APICI DOPPI
		System.out.println(text);
		System.out.println(text.toUpperCase());
		System.out.println(text.toLowerCase());
		System.out.println(text.length());
		System.out.println(text.charAt(0));


		System.out.println("****************************** ARRAYS ****************************************************");
		int[] interi = new int[4];
		System.out.println(interi[0]);

		String[] seasons = {"Spring", "Summer", "Autumn", "Winter"};
		// seasons[4] = "New season"; // <--------- ArrayIndexOutOfBoundsException, cioè siamo andati oltre i limiti dichiarati dell'array


		String[] seasons2 = new String[4];
		// System.out.println(seasons2[0].length()); // <---------- NullPointerException, cioè non posso usare un metodo su qualcosa null
		seasons2[0] = "Spring";
		seasons2[1] = "Summer";
		seasons2[2] = "Autumn";
		seasons2[3] = "Winter";
		// seasons2[4] = "New season"; // <--------- ArrayIndexOutOfBoundsException, cioè siamo andati oltre i limiti dichiarati dell'array

		System.out.println(seasons2); // <--------- Non è la maniera corretta per stampare gli array
		System.out.println(Arrays.toString(seasons2)); // <--------------- Questa lo è


		System.out.println("****************************** METHODS **********************************************");
		int result = sum(2, 2);
		System.out.println(result);

		printSum(2, 2);


		System.out.println("****************************** SCANNER ************************************************");
		Scanner scanner = new Scanner(System.in);

		System.out.println("Ciao Utente, forniscimi il tuo nome");
		String name = scanner.nextLine(); // <-- Si ferma ad aspettare che l'utente inserisca il proprio nome e prema invio

		System.out.println("Ciao " + name);

		System.out.println("Ora inserisci il primo numero ");
		int n1 = Integer.parseInt(scanner.nextLine()); // Integer.parseInt() converte testo in numeri interi

		System.out.println("Ora inserisci il secondo numero ");
		int n2 = Integer.parseInt(scanner.nextLine());

		printSum(n1, n2);

	}


	static int sum(int num1, int num2) {
		int r = num1 + num2;
		return r;
	}

	static void printSum(int num1, int num2) {
		System.out.println("La somma è: " + (num1 + num2));
	}

}
