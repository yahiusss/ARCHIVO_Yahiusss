package IF_ELSE_SWITCH;

import java.util.Scanner;

public class E2es_impar_SWITCH {
	public static void main (String[]arg) {
		Scanner sc = new Scanner(System.in);
	
		System.out.println("Dame un numero: ");
		int numero = sc.nextInt();
		
		switch (numero % 2) {
			case 0: System.out.println(" es par ");break;
			default: System.out.println(" es impar");break;
			
		}
		sc.close();
	}
}
