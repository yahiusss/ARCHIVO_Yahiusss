package IF_ELSE_SWITCH;

import java.util.Scanner;

public class E4_Clasificacion_notas_SWITCH {

	public static void main(String[] args) {
		
		try (Scanner sc = new Scanner(System.in)){
			/*- Todo lo que pongas dentro de los paréntesis () después de try es un 
			 *  recurso que se cierra solo.
			-   Esto evita tener que llamar a sc.close() manualmente y 
			    previene fugas de recursos.
			 */
			System.out.print("Introduce la nota del examen: ");
			
			int nota = sc.nextInt() ;
				
			switch (nota) {
		    case 0, 1, 2, 3, 4 -> System.out.println("Insuficiente");
		    case 5, 6 -> System.out.println("Suficiente");
		    case 7 -> System.out.println("Bien");
		    case 8, 9 -> System.out.println("Notable");
		    case 10 -> System.out.println("Sobresaliente");
		    default -> System.out.println("Nota debe estar entre 0 Y 10");
			}			
		}	
	}
}
