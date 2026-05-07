package ejercicio6;

import java.util.Scanner;

public class ejercicio6 {
	
	public static void main(String[] args) {
		
        Scanner entrada = new Scanner(System.in);
        
        int opcion = 0;	
        int mejorPuntaje = 0;
        while (opcion != 3) {
	        
	      
	        System.out.println("Elija una de las opciones");
	        System.out.println("1- Registrar puntaje");
	        System.out.println("2- Mostrar puntaje");
	        System.out.println("3- Salir");
	        opcion = entrada.nextInt();
	        
	        switch (opcion) {
	        
	        case 1: System.out.println("Ingrese un puntaje");
	        int puntajeIng = entrada.nextInt();
	        if (puntajeIng > mejorPuntaje) {
	        mejorPuntaje = puntajeIng; 
	        }
	        System.out.println("Puntaje registrado");
	        		break;
	        case 2: 
	        	System.out.println("Tu mejor puntaje es: " + mejorPuntaje);
	        		break;
	        case 3: System.out.println("Saliste de tu programa");
	        		break;
	        default:
	        	System.err.println("Error");
	        }
        }
		
	}
	
}
