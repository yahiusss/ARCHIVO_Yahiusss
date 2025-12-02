package IF_ELSE_SWITCH;

import java.util.Scanner;

public class E4_Clasificacion_notas {

	public static void main (String[]arg) {
		
		try (Scanner sc = new Scanner(System.in)){
			/*- Todo lo que pongas dentro de los paréntesis () después de try es un 
			 *  recurso que se cierra solo.
			-   Esto evita tener que llamar a sc.close() manualmente y 
			    previene fugas de recursos.
			 */
			System.out.print("Introduce la nota del examen: ");
			
			int nota = sc.nextInt() ;
			
			if (nota < 5) {
					System.out.println(" Insuficiente ");
			}
			else if (nota == 5 || nota == 6) {
				System.out.println(" suficiente ");
			}
			else if (nota == 7 ) {
				System.out.println(" bien ");
			}
			else if (nota == 8 || nota == 9) {
				System.out.println(" notable ");
			}
			else if (nota == 10) {
				System.out.println(" sobresaliente ");
			}
				
		}
		
	}
	
}
