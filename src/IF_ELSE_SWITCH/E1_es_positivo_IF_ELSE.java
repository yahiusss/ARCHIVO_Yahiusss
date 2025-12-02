package IF_ELSE_SWITCH;

import java.util.Scanner;
public class E1_es_positivo_IF_ELSE {
	

	public static void main(String[] args) {
		
	Scanner sc = new Scanner(System.in);
		System.out.print("Dame un numero: ");
	
		int numero = sc.nextInt();
	
	if (numero > 0 ) {
		System.out.println(" es positivo. ");
		}
	else if (numero < 0){
		System.out.println(" es negativo");
	}
	else {
		System.out.println(" es cero");
	}
	sc.close();
  }
}


/*
Pide un número al usuario.

Muestra si es positivo, negativo o cero
*/