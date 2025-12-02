package Arrays;

import java.util.ArrayList;
import java.util.Scanner;

public class Lista_de_compras {

	
		
		
		
		static ArrayList<String> lista = new ArrayList<>();
		
		public static void main(String[] args) {
			
			int opcion;
			
			do {
				System.out.println("----- menu -----");
				System.out.println("1-Añadir producto");
				System.out.println("2-Eliminar producto por nombre. ");
				System.out.println("3-Mostrar productos");
				System.out.println("4-Buscar productos");
				System.out.println("5-Salir");
				
				Scanner sc = new Scanner(System.in);
				opcion = sc.nextInt();
				
				switch (opcion) {
				case 1:añadir(sc);break;
				case 2:eliminar(sc);break;
				case 3:mostrar();break;
				case 4:buscar(sc);break;
				case 5:System.out.println("saliendo ...");break;
				}
				
				
			}
			while(opcion != 5);
			System.out.println("saliendo ...");
			System.out.println(" ¡ Adios !");
			
	}

		private static void buscar(Scanner sc) {
			sc.nextLine();
			System.out.println("producto a buscar: ");
			String producto=sc.nextLine().toLowerCase(); // Convertimos a minúsculas para búsqueda flexible

			boolean encontrado = false;
			
			for (int i = 0; i < lista.size(); i++) {
				
				String actual= lista.get(i).toLowerCase();
				
				if (actual.contains(producto)) {
					System.out.println(i+" - "+ lista.get(i));
					encontrado=true;
				}
				
			}
			if (!encontrado) {
			    System.out.println("Producto no encontrado");
			}
				
		}

		private static void eliminar(Scanner sc) {
			sc.nextLine();
			System.out.println("producto a borrar: ");
			String producto=sc.nextLine();
			
			if (lista.contains(producto)) {
				lista.remove(producto);
				System.out.println("Producto borrado");
				
			}
			else {
				System.out.println("Producto no encontrado.");
			}	
		}

		private static void añadir(Scanner sc) {
			sc.nextLine();
			System.out.println("producto a añadir: ");
			String producto=sc.nextLine();
			lista.add(producto);
			mostrar();
			
		}

		private static void mostrar() {
			System.out.println("Lista de productos actualizada: ");
			for (int i=0 ; i<lista.size(); i++) {
				
				System.out.println(i+ "-"+ lista.get(i));
			}
			
		}

}
