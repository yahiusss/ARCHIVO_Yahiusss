package Ejercicio_TRY_CATCH;

import java.util.Scanner;

public class Tiene_letra_numero {

	public static void main(String[] args) {
		
	 
		System.out.println("Dame un texto:");
		
		Scanner sc = new Scanner(System.in);
		String texto = sc.nextLine();
		
		if (contieneNumeros(texto)) {
			System.out.println("El texto tiene numeros");
		}
		else
			System.out.println("El texto no tiene numeros.");
		
		if (contieneLetras(texto)) {
			System.out.println("El texto tiene letras");
		}
		else
			System.out.println("El texto NO tiene letras.");
		
		sc.close();
	}
//______________________________________________________________________________________	

	public static boolean contieneNumeros(String texto) { 
					
			for(int i=0; i<texto.length(); i++) {
				if(Character.isDigit(texto.charAt(i))) 
			return true;	  ///encontro un numero	
			}			
			return false;  // NO encontro numero						
	}	

//______________________________________________________________________________________
	
	public static boolean contieneLetras(String texto) {
		
			for (int i=0; i<texto.length(); i++) {
				if(Character.isAlphabetic(texto.charAt(i))) {
			return true;
				}		
			}
			return false;
	}
}