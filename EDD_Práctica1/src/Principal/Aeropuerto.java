package Principal;

public class Aeropuerto {
	
	private String idAeropuerto;
	private String nombre;
	private String ciudad;
	private boolean internacional;
	
	public static int aero = 0;
	
	public Aeropuerto(String nombre, String ciudad, boolean internacional) {
		super();
		this.idAeropuerto = "aeropuerto_" + ++aero;
		this.nombre = nombre;
		this.ciudad = ciudad;
		this.internacional = internacional;
	}


	public String getIdAeropuerto() {
		return idAeropuerto;
	}


	public void setIdAeropuerto(String idAeropuerto) {
		this.idAeropuerto = idAeropuerto;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}


	public boolean isInternacional() {
		return internacional;
	}


	public void setInternacional(boolean internacional) {
		this.internacional = internacional;
	}
	
	

}
