package IF_ELSE_SWITCH;

import java.util.Scanner;

public class E2_par_impar_IF_ELSE {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.print("Dame un numero: ");
		int numero = sc.nextInt();
		
		if (numero % 2 != 0) {
			System.out.println(" es impar");
		}
		else {
			System.out.println(" es par");
		}
	sc.close();
	}
}
