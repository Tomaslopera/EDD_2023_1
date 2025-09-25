package Principal;

public class Empleado extends Persona{
	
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

}
