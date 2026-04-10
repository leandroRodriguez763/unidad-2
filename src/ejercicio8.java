import java.util.Scanner;

public class ejercicio8 {

	public static void main(String[] args) {
		
        Scanner entrada = new Scanner(System.in);
        
        int cantAlumnos;
        int edadAlumnos;
        String nombreAlumno;
        
        System.out.println("Elija una de las opciones:");
		System.out.println("1- Registrar alumnos");
		System.out.println("2- Mostrar cantidad de inscriptos");
		System.out.println("3- Clasificación Automática");
		char Elección = entrada.next().charAt(0);
		
		//Eleccion del usuario
		switch (Elección) {
		
		//Caso 1: Registra los alumnos a traves del usuario por la terminal
			case '1':
				System.out.println("Cuantos alumnos estan registrados?");
				cantAlumnos = entrada.nextInt();
				
					for (i = 0; i < cantAlumnos; cantAlumnos++) {
						System.out.println("alumno " + (i+1) + " : ");
						nombreAlumno = entrada.next();
					}
					
					for (x = 0; x < cantAlumnos; cantAlumnos++) {
						System.out.println("Indique la edad de los alumnos: " + (i+1) + " : ");
						edadAlumnos = entrada.nextInt();
					}
											break;
		//Caso 2: Muestra los nombres de los alumno inscriptos que indico el usuario
			case '2':
				for (int i = 0: i ) {
				System.out.println("Alumnos Inscriptos:");
				System.out.println("Alumnos: " + nombreAlumno);
				
					if ( nombreAlumno.isBlank() ) {
						System.err.println("No deje espacio en blanco en un nombre. Intentelo de nuevo");
					}
				}
											break;
			default:
				System.out.println("Error");
			}
		
		//Registro automatico de edad
		if ( edadAlumnos >= 18 ) {
			
		}
		
		if (edadAlumnos < 18) {
			
		}
		
		System.out.println("¡Programa finalizado!");
		
	}
	
}
