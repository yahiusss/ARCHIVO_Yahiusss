package IF_ELSE_SWITCH;

import java.util.Scanner;

public class E3_mayor_de_3_IF_ELSE {
	
	public static void main (String[]arg) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Dame primer numero: ");
		int numero1 = sc.nextInt();
		System.out.print("Dame segundo numero: ");
		int numero2 = sc.nextInt();
		System.out.print("Dame tercer numero: ");
		int numero3 = sc.nextInt();
		
		
		if (numero1 >= numero2 && numero1 >= numero3) {
		
			System.out.println("El mayor es "+ numero1);
		}
		else if (numero2 >= numero1 && numero2 >= numero3) {
			System.out.println("El mayor es "+ numero2);
		}
		else {
			System.out.println("El mayor es "+ numero3);
		}
		sc.close();
	}
}
