package Principal;

import java.util.Arrays;
import java.util.Date;

public class Cliente {

	private String id;
	private String nombre;
	private String telefono;
	private Pedido[] pedidos;
	
	public static int clientes = 0;
	
	public Cliente(String nombre, String telefono) {
		super();
		this.id = "cliente_" + ++clientes;
		this.nombre = nombre;
		this.telefono = telefono;
		this.pedidos = new Pedido[0];
	}
	
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public Pedido[] getPedidos() {
		return pedidos;
	}

	public void setPedidos(Pedido[] pedidos) {
		this.pedidos = pedidos;
	}

	public void addPedido(String tipoCarga, Ciudad origen, Ciudad destino, Date fechaSolicitud, Date fechaViaje) {
		pedidos = Arrays.copyOf(pedidos, pedidos.length + 1);
		pedidos[pedidos.length - 1] = new Pedido(tipoCarga, origen, destino, fechaSolicitud, fechaViaje);
	}
	
}


class Empresa extends Cliente{
	
	private String sector;

	public Empresa(String nombre, String telefono, String sector) {
		super(nombre, telefono);
		this.sector = sector;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}
	
}


class Persona extends Cliente{
	
	private String cedula;
	private Afiliado afiliado;
	
	public Persona(String nombre, String telefono, String cedula) {
		super(nombre, telefono);
		this.cedula = cedula;
	}

	public Persona(String nombre, String telefono, String cedula, String direccion, String telExtra) {
		super(nombre, telefono);
		this.cedula = cedula;
		afiliado.setDireccion(direccion);
		afiliado.setTelExtra(telExtra);
	}
	
}
