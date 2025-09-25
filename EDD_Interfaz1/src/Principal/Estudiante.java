package Principal;

public class Estudiante extends Persona {
	
	private int grado;
	private String institucion;

	public Estudiante(String nombre, int grado, String institucion) {
		super(nombre);
		this.grado = grado;
		this.institucion = institucion;
	}

	@Override // En cada clase que se cree está obligado a sobreescribir los métodos abstractos
	public String DameDescripcion() {
		return "Nombre: " + super.getNombre() + "\n"
				+ "Institución: " + institucion + "\n"
				+ "Grado: " + grado;
	}

	
}
