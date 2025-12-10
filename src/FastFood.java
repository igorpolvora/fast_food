import java.util.Locale;
import java.util.Scanner;

public class FastFood {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int code = sc.nextInt();
		int amout = sc.nextInt();
		
		double total = sc.nextDouble();
		
		if (code == 1) {
			total = amout * 4.00;
		}
		else if (code == 2) {
			total = amout * 4.5;
		}
		else if (code == 3) {
			total = amout * 5.0;
		}
		else if (code == 4) {
			total = amout * 2.0;
		}
		else {
			total = amout * 1.5;
		}

	System.out.printf("Total: R$ %.2f%n", total);
		
		
		
		
		
		
		sc.close();
	}

}
