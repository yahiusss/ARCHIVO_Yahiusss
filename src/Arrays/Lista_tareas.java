package Arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class Lista_tareas {
	
	
	
	static ArrayList<String> tareas = new ArrayList<>();
	
	public static void main(String[] args) {
		
		int opcion;
		Scanner sc = new Scanner(System.in);
		
		do {
			System.out.println("----menu----");
			System.out.println("1-Añadir tarea.");
			System.out.println("2-Eliminar tarea.");
			System.out.println("3-Mostrar tareas.");
			System.out.println("4-Salir.");
			
			System.out.println("..... elige opcion .....");
			opcion=sc.nextInt();
			
			switch (opcion) {
			case 1:añadir(sc);break;
			case 2:eliminar(sc);break;
			case 3:mostrar();break;
			case 4: System.out.println("Saliendo...");break;
			}
			if (opcion < 1 || opcion > 4) {
				System.out.println("Opcion no valida, prueba otra vez.");
			}
		}
		while(opcion != 4);
			System.out.println( "Adios");
		
		
		
	}//main

	private static void añadir(Scanner sc) {
		sc.nextLine();
		System.out.println("Tarea a añadir: ");
		String tarea = sc.nextLine();
		
		tareas.add(tarea);
		System.out.println("Tarea '"+ tarea + "'  añadida.");
		
		
	}

	private static void eliminar(Scanner sc) {
		
		System.out.println("Tarea a borrar: ");
		for (int i=0 ; i<tareas.size() ; i++) {
			System.out.println(i + "-" + tareas.get(i));
			
		}
		sc.nextLine();
		int tareaBorrar = sc.nextInt();
		tareas.remove(tareaBorrar);
		System.out.println("Borrando tarea  '" + tareaBorrar + "'");
		
		mostrar();
	}

	private static void mostrar() {
		System.out.println("Listado de tareas actualizado");
		for (int i=0 ; i<tareas.size() ; i++) {
			System.out.println(i + "-" + tareas.get(i));
		}
		
	}

}
