package Principal;

public class Afiliado {
	
	private String direccion;
	private String telExtra;
	private int puntos;
	
	public Afiliado(String direccion, String telExtra) {
		super();
		this.direccion = direccion;
		this.telExtra = telExtra;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getTelExtra() {
		return telExtra;
	}

	public void setTelExtra(String telExtra) {
		this.telExtra = telExtra;
	}

	public int getPuntos() {
		return puntos;
	}

	public void setPuntos(int puntos) {
		this.puntos = puntos;
	}
	
	

}
