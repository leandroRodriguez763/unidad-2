package ejercicio7;

import java.util.Scanner;

public class ejercicio7 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        
        char Eleccion;
        
        do { //Opciones a elegir 
	        System.out.println("Elija una opción:");
	        System.out.println("1- Registrar producto");
	        System.out.println("2- Mostrar ultimo producto");
	        System.out.println("3- Salir");
	
	        Eleccion = entrada.next().charAt(0);
	
	        String Stock = "";
	        int unidades = 0;
	  
	        switch (Eleccion) {
	
	            case '1':
	                System.out.println("Ingrese el nombre del Stock:");
	                Stock = entrada.next();
	
		                while (Stock.isBlank()) { //No se podra ingresar nombres con solo barra espaciadora 
		                    System.out.println("Nombre vacío, ingrese nuevamente:");
		                    Stock = entrada.next();
		                }
		
		                System.out.println("Ingrese unidades (no negativas):");
		                unidades = entrada.nextInt();
		
		                while (unidades < 0) { //No se podra ingresar numeros negativos
		                    System.out.println("No puede ser negativo, ingrese nuevamente:");
		                    unidades = entrada.nextInt();
		                }
	
	                						break;
	
	            case '2': //Registrar ultimo producto ingresado
	                System.out.println("Ultimo producto ingresado:");
	                System.out.println(Stock + " - " + unidades);
	                						break;
	                
	            case '3': //Opcion para salir del programa
	            	System.out.println("Usted decidio salir del programa");
	
	            default: //Al ingresar un caracter que no sea dentro del rango de numeros a elejir, dara error
	                System.out.println("Error. ingrese un solo numero en la elección");
	        }
		
	        	//Advertencias de cantidad del producto
		        if (unidades < 5) {
		            System.out.println("Quedan menos de 5 unidades. Ingrese más para llenar el Stock: ");
		            unidades = entrada.nextInt();
		        }
		        else if (unidades == 5) {
		        	System.out.println("Advertencia: Ahi pocas unidades en el Stock. Ingrese más: ");
		        	unidades = entrada.nextInt();
		        }
		        else if ( unidades > 5) {
		        	System.out.println("Unidades en el Stock: " + unidades + " Restantes");
		        }
		      
        
        }	while (Eleccion != '3');
	
        System.out.println("¡Programa finalizado!");
    
    }
}
