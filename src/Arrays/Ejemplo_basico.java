package Arrays;

import java.util.ArrayList;

public class Ejemplo_basico {


	public static void main(String[] args) {
		
		ArrayList<String> frutas = new ArrayList<>();
		
		frutas.add("manzana");
		frutas.add("uvas");
		
		System.out.println(frutas);   // mostrará: [manzana, uvas]
	
		System.out.println("Lista de frutas: ");
		for (String fruta : frutas) {
			System.out.println(fruta);    // mostrará: Lista de frutas: 
										//             manzana
										//             uvas
		}
		for (int i=0 ; i<frutas.size() ; i++) {
			
			System.out.println(i + " - " + frutas.get(i));  // lista las posiciones del array
										// mostrara:    0 - manzana
										//	    		1 - uvas

		}
	
	}

}


/*
🔧 Métodos clave de ArrayList:
Método	Descripción
add()	Añade un elemento al final
get(indice)	Obtiene el valor en esa posición
remove(indice)	Elimina el elemento en esa posición
remove(objeto)	Elimina la primera coincidencia
size()	Devuelve la cantidad de elementos
clear()	Borra toda la lista
isEmpty()	Retorna true si está vacía
lista
lista.indexOf(producto) → te da la primera posición donde aparece.
*/
