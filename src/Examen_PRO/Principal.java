package Examen_PRO;

import java.util.Scanner;

public class Principal {

	private static String [] Letras = {"a","b,","c","d","e","f","g","h","i","j","A","B,","C","D","E","F","G","H","I","J"};
	private static int [] Numeros = {0,1,2,3,4,5,6,7,8,9};
	private static String [] Simbolos = {"@","#","$","%","&","/","-","_"};
	private static Scanner input = new Scanner(System.in);
	
	
//////////////////////////////////////////////////////////////////////////////////////////////////////	
	
	//menu//
	
	private static void menu() {
		System.out.println("________ elige una opcion ________");
		System.out.println(" 1. Imprimir listas Arrays");
		System.out.println(" 2. generar contraseña sencilla.");
		System.out.println(" 3. generar contraseña compleja");
		System.out.println(" 4. salir");
	}
	
//////////////////////////////////////////////////////////////////////////////////////////////////////
	
	// principal //
	public static void main(String[] args) {
	
	while (true) {
		Principal.menu();
		String option = input.next();

		switch (option) {
							case "1":
									 //Principal.mostrarArrays();
									break;
							case "2":
									//generarSimple();
									break;
							case "3":
									//generarCompleja();
									break;
							case "4":
									System.out.println("Saliendo del programa...  ¡ adios !");
									return;
							default:
									System.out.println("Opcion no valida.");
										
				}//switch
		}//while
	}//main
	
	
}

