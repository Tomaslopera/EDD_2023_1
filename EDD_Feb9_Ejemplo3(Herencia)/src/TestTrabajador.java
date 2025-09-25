
public class TestTrabajador {

public static void main(String[] args) {
		
		Trabajador t = new Trabajador("Juan Gonzalez", 400, 23); // se ha creado un nuevo trabajador 
		System.out.println("El Salario es: " + t.salario());
		TrabajadorLimpieza l = new TrabajadorLimpieza("Maria Linares", 250, 19,50, 40); // se ha creado un nuevo Empleado de Limpieza 
		System.out.println("El salario es: " + l.salario());
		
	}
	
}
