package Principal;

public class Empleado extends Persona implements Comparable{ // Comparable es una interfaz para comparar arreglos
	
	private double sueldo;
	private String empresa;

	public Empleado(String nombre, double sueldo, String empresa) {
		super(nombre);
		this.sueldo = sueldo;
		this.empresa = empresa;
	}
	
	// En cada clase que se cree está obligado a sobreescribir los métodos abstractos
	public String DameDescripcion() {
		return "Nombre: " + super.getNombre() + "\n"
				+ "Empresa: " + empresa + "\n"
						+ "Sueldo: " + sueldo;
	}
	
	public int compareTo (Object miObjeto) {
		 
		Empleado otroEmpleado = (Empleado) miObjeto; //Me permite comparar este empleado con otro
		
		if (this.sueldo < otroEmpleado.sueldo) {
			return -1;
		}
		
		if (this.sueldo > otroEmpleado.sueldo) {
			return 1;
		}
		
		return 0;
		
		//Aquí sobreescribimos la interfaz "Compare" - Que se usa para ordenar arreglos (En este caso a partir del sueldo)
		
	}

}
