package Principal;

import java.util.Date;

public class Cliente {

	private String idCliente;
	private String nombre;
	private String nacionalidad;
	private int millas;
	private Date fechaNacimiento;
	private boolean VIP;
	
	public static int clientes = 0;
	
	public Cliente(String nombre, String nacionalidad, int millas, Date fechaNacimiento,
			boolean vIP) {
		super();
		this.idCliente = "cliente_" + ++clientes;
		this.nombre = nombre;
		this.nacionalidad = nacionalidad;
		this.millas = 0;
		this.fechaNacimiento = fechaNacimiento;
		VIP = vIP;
	}

	public String getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(String idCliente) {
		this.idCliente = idCliente;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getNacionalidad() {
		return nacionalidad;
	}

	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}

	public int getMillas() {
		return millas;
	}

	public void setMillas(int millas) {
		this.millas += millas;
	}

	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public boolean isVIP() {
		return VIP;
	}

	public void setVIP(boolean vIP) {
		VIP = vIP;
	}
	
	
	
}
