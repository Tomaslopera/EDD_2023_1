package Principal;

public class Chofer {
	
	private String licencia;
	private String nombre;
	private double experiencia;

	public Chofer(String licencia, String nombre, double experiencia) {
		super();
		this.licencia = licencia;
		this.nombre = nombre;
		this.experiencia = experiencia;
	}
	
	public String getLicencia() {
		return licencia;
	}
	
	public void setLicencia(String licencia) {
		this.licencia = licencia;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public double getExperiencia() {
		return experiencia;
	}
	
	public void setExperiencia(double experiencia) {
		this.experiencia = experiencia;
	}
	
	

}
