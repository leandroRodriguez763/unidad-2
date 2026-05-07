package ejercicio8;

import java.util.Scanner;

public class ejercicio8 {

	public static void main(String[] args) {
        int edadAlumno = 0;
        Scanner entrada = new Scanner(System.in);
        
        int cantAlumnos = 0;

        String nombreAlumno = null;
        
        System.out.println("Elija una de las opciones:");
		System.out.println("1- Registrar alumnos");
		System.out.println("2- Mostrar cantidad de inscriptos");
		char Elección = entrada.next().charAt(0);
		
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
				System.out.println("Alumnos Inscriptos:");
				System.out.println("Alumnos: " + nombreAlumno);
					if ( nombreAlumno.isBlank() ) {
						System.err.println("No deje espacio en blanco en un nombre. Intentelo de nuevo");
					}
				}								break;
			default:
				System.out.println("Error");
			}
		
		System.out.println("¡Programa finalizado!");
	}
}
