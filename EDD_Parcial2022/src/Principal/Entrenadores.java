package Principal;

import java.util.Arrays;

public class Entrenadores {

	private String cedula, nombres, apellidos;
	private Clientes[] cliente;

	public Entrenadores(String cedula, String nombres, String apellidos) {
		super();
		this.cedula = cedula;
		this.nombres = nombres;
		this.apellidos = apellidos;
	}

	public String getCedula() {
		return cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	
	public Clientes[] getCliente() {
		return cliente;
	}

	public void setCliente(Clientes cliente) {
		this.cliente = Arrays.copyOf(this.cliente, this.cliente.length + 1);
		this.cliente[this.cliente.length - 1] = cliente;
	}
	
}
