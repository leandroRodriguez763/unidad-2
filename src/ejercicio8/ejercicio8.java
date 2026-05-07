package ejercicio8;

import java.util.Scanner;

public class ejercicio8 {

	public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        
        int edadAlumno = 0;
        int cantAlumnos = 0;
        String nombreAlumno = null;
        int Elección = 0;
        
        while (Eleccion != 3)
        System.out.println("Elija una de las opciones:");
		System.out.println("1- Registrar alumnos");
		System.out.println("2- Mostrar cantidad de inscriptos");
		System.out.println("3- Salir");
		Elección = entrada.next().charAt(0);
		
		//Eleccion del usuario
		switch (Elección) {
		
		//Caso 1: Registra los alumnos a traves del usuario por la terminal
			case '1':
				System.out.println("Cuantos alumnos estan registrados?");
				cantAlumnos = entrada.nextInt();
				
					for (int i = 0; i < cantAlumnos; i++) {
						System.out.println("alumno " + (i+1) + " : ");
						nombreAlumno = entrada.next();
					}
					
					for (int x = 0; x < cantAlumnos; x++) {
						System.out.println("Indique la edad de los alumnos: " + (x+1) + " : ");
						edadAlumno = entrada.nextInt();
						//Registro automatico de edad

						if ( edadAlumno >= 18 ) { 
							System.out.println("El alumno puede entrar");
						}
						if (edadAlumno < 18) {
							System.out.println("El alumno no puede entrar");			
						}	
					}
											break;
		//Caso 2: Muestra los nombres de los alumno inscriptos que indico el usuario
			case '2':
				for (int i = 0; i < cantAlumnos; i++ ) {
				System.out.println("Cantidad de alumnos: " + cantAlumnos);
				}								break;
			default:
				System.out.println("Error");
			}
		
		System.out.println("¡Programa finalizado!");
	}
}
