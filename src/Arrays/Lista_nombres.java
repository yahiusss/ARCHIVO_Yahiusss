package Arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class Lista_nombres {
	
	 static ArrayList <String> nombres = new ArrayList<>();
	
	

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int opcion;
		do {
				
				System.out.println("----- menu -----");
				System.out.println("1-Añadir nombre.");
				System.out.println("2-Eliminar nombre por posicion. ");
				System.out.println("3-Mostrar nombres");
				System.out.println("4-Salir");
				
				opcion = sc.nextInt();
				sc.nextLine();
				switch(opcion) {
				case 1:añadir(sc);break;
				case 2:eliminar(sc);break;
				case 3:mostrar();break;
				}
				if (opcion <1 || opcion >4) {
					System.out.println("opcion no valida, prueba otra vez.");
				}
		}
		while(opcion != 4);
				System.out.println("saliendo ...");
				System.out.println(" ¡ Adios !");
	}



private static void añadir(Scanner sc) {
			System.out.println("Nombre a añadir: ");
			
			String nombreNuevo = sc.nextLine();
			nombres.add(nombreNuevo);
			
	}
private static void eliminar(Scanner sc) {
			
			mostrar();
				System.out.println("Que nombre deseas eliminar?: ");
				int aBorrar = sc.nextInt();
				
				System.out.println("borrando "+ nombres.get(aBorrar)+ "...");
				System.out.println("borrado");
				nombres.remove(aBorrar);
			}
	
private static void mostrar() {
	System.out.println("Listado de nombres: ");
	for (int i=0 ; i<nombres.size(); i++) {
		System.out.println(i + " - "+ nombres.get(i));
		}
  	}
}//fin Lista_nombres
