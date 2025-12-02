package IF_ELSE_SWITCH;

import java.util.Scanner;

public class E5_menu_operaciones {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int operacion;
		
		do {
			
		System.out.println("----- menu -----");
		System.out.println("1 - Sumar numeros.");
		System.out.println("2 - Restar numeros.");
		System.out.println("3 - Multiplicar numeros.");
		System.out.println("4 - Dividir numeros.");
		System.out.println("5 - Salir.");
		
		System.out.print("Elije una operacion:");
		
		operacion = sc.nextInt();
			
			switch (operacion) {
				case 1:sumar(sc);break;
				case 2:restar(sc);break;
				case 3:multiplicar(sc);break;
				case 4:dividir(sc);break;
				case 5:salir();break;
				default:System.out.println("Opcion no posible");
				
			/*  
						En la forma " -> "  ya no hace falta BREAK;
						
			    case 1 -> sumar(sc);
			    case 2 -> restar(sc);
			    case 3 -> multiplicar(sc);
			    case 4 -> dividir(sc);
			    case 5 -> salir();
			    default -> System.out.println("Opción no válida");
			*/
			}	
		}	
			while (operacion != 5);
		sc.close();
				
	}
		
		
		
	

	private static void salir() {
		System.out.println("gero arte - adios ");
		
		System.exit(0);
		
	}

	private static void dividir(Scanner sc) {
		int num1, num2;
		System.out.println("Dame un numero: ");
		num1= sc.nextInt();
		System.out.println("Dame otro numero: ");
		num2= sc.nextInt();
			if (num2 == 0) {
			System.out.println("No se puede dividir entre cero.");
			}
			else {
				int resultado = num1 / num2;
				System.out.printf("%d / %d = %d \n", num1, num2, resultado);
		}
		
	}

	private static void multiplicar(Scanner sc) {
		int num1, num2;
		System.out.println("Dame un numero: ");
		num1= sc.nextInt();
		System.out.println("Dame otro numero: ");
		num2= sc.nextInt();
		int resultado = num1 * num2;
		System.out.printf("%d x %d = %d \n", num1, num2, resultado);
	}

	private static void restar(Scanner sc) {
		int num1, num2;
		System.out.println("Dame un numero: ");
		num1= sc.nextInt();
		System.out.println("Dame otro numero: ");
		num2= sc.nextInt();
		int resultado = num1 - num2;
		System.out.printf("%d - %d = %d \n", num1, num2, resultado);
		
	}

	private static void sumar(Scanner sc) {
		int num1, num2;
		System.out.println("Dame un numero: ");
		num1= sc.nextInt();
		System.out.println("Dame otro numero: ");
		num2= sc.nextInt();
		int resultado = num1 + num2;
		System.out.printf("%d + %d = %d \n", num1, num2, resultado);
	}
}
