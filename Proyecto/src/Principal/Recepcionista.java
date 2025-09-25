package Principal;

public class Recepcionista extends Empleado {
	
	private String id;
	public static int idInt = 0;

	public Recepcionista(String nombre, String cedula, String telefono, double sueldo) {
		super(nombre, cedula, telefono, sueldo);
		id = "Recepcionista_" + ++idInt;
	}
	
	
	
}
