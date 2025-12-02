package Ejercicio_TRY_CATCH;

import java.util.Scanner;

public class try_catch_OPCIONAL {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
	
		boolean correcto = false;
		while (!correcto)
		
			dameNumeros(sc);
		}
	
    
	private static void dameNumeros(Scanner sc) {
		
		    boolean correcto = false;

		    while (!correcto) {

		        try {
		            System.out.println("Dame un numero: ");
		            int numero1 = Integer.parseInt(sc.nextLine());

		            System.out.println("Dame otro numero: ");
		            int numero2 = Integer.parseInt(sc.nextLine());

		            int resultado = numero1 / numero2;

		            System.out.printf("%d / %d = %d\n", numero1, numero2, resultado);
		            correcto = true;

		        } catch (NumberFormatException e) {
		            System.out.println("Debes poner un número válido.\n");

		        } catch (ArithmeticException e) {
		            System.out.println("No se puede dividir entre cero.\n");
		        }
		    }
	} 
}

