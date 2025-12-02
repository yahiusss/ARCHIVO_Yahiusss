package Ejercicio_TRY_CATCH;

import java.util.Scanner;

public class try_catch_numero {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		try {
				System.out.println("Introduce un numero:");
				int numero = Integer.parseInt(sc.nextLine());///////  aqui analiza:Convierte la cadena en numero, si no es numero lanza excepcion
				System.out.println("El numero es: "+ numero);
				}
		catch (NumberFormatException e){                  ///////  aqui excepcion tipo numerica, (Exception e) para casi todo
				System.out.println("El numero no es correcto");
		}	
		sc.close();
	}
}
