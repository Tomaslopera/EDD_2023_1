package Principal;

abstract class Persona {
	
	private String Nombre;
	
	public Persona(String nombre) {
		super();
		Nombre = nombre;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public void DameNombre () {
		System.out.println("Nombre: " + Nombre);
	}
	
	public abstract String DameDescripcion(); //Se usa para poder modificar este método en cada una de las clase que hereda. 
	

}
