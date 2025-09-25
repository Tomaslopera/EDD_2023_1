package Principal;

import java.util.Arrays;
import java.util.Date;

public class Rapido {
	
	private Viaje[] viajes;
	private Trayecto[] trayectos;
	private Chofer[] choferes;
	private Cliente[] clientes;
	private Camion[] camiones;

	public Rapido() {
		super();
		viajes = new Viaje[0];
		trayectos = new Trayecto[0];
		choferes = new Chofer[0];
		clientes = new Cliente[0];
		camiones = new Camion[0];
	}
	
	public void addCamion(String marca, String modelo, double capacidad) throws EParametrosNoValidos {
		if (marca == null || modelo == null || capacidad <= 0)
			throw new EParametrosNoValidos();
		
		camiones = Arrays.copyOf(camiones, camiones.length + 1);
		camiones[camiones.length - 1] = new Camion(marca, modelo, capacidad);
	}
	
	public void addEmpresa(String nombre, String telefono, String sector) throws EParametrosNoValidos {
		if (nombre == null || telefono == null || sector == null)
			throw new EParametrosNoValidos();
		
		clientes = Arrays.copyOf(clientes, clientes.length + 1);
		clientes[clientes.length - 1] = new Empresa(nombre, telefono, sector);
	}
	
	public void addPersona(String nombre, String telefono, String cedula) throws EParametrosNoValidos {
		if (nombre == null || telefono == null || cedula == null)
			throw new EParametrosNoValidos();
		
		clientes = Arrays.copyOf(clientes, clientes.length + 1);
		clientes[clientes.length - 1] = new Persona(nombre, telefono, cedula);
	}
	
	public void addPersonaAfiliada(String nombre, String telefono, String cedula, String direccion, String telExtra) throws EParametrosNoValidos {
		if (nombre == null || telefono == null || cedula == null || direccion == null || telExtra == null)
			throw new EParametrosNoValidos();
		
		clientes = Arrays.copyOf(clientes, clientes.length + 1);
		clientes[clientes.length - 1] = new Persona(nombre, telefono, cedula, direccion, telExtra);
	}
	
	public void addChofer(String licencia, String nombre, double experiencia) throws EParametrosNoValidos {
		if (licencia == null || nombre == null || experiencia < 0)
			throw new EParametrosNoValidos();
		
		choferes = Arrays.copyOf(choferes, choferes.length + 1);
		choferes[choferes.length - 1] = new Chofer(licencia, nombre, experiencia);
	}
	
	public void addViaje(Date fecha, Date hora, Chofer chofer, Camion camion, Ciudad[] ciudades) throws EParametrosNoValidos{
		if (fecha == null || hora == null || chofer == null || camion == null)
			throw new EParametrosNoValidos();
		
		viajes = Arrays.copyOf(viajes, viajes.length + 1);
		viajes[viajes.length - 1] = new Viaje(fecha, hora, chofer, camion, ciudades);
	}
	
	public void addPedidoCliente(String nombre, String tipoCarga, Ciudad origen, Ciudad destino, Date fechaSolicitud, Date fechaViaje) throws EParametrosNoValidos, ENoDisponible {
		if (nombre == null || tipoCarga == null || fechaSolicitud == null || fechaViaje == null)
			throw new EParametrosNoValidos();
		
		int i = -1;
		
		while(++i < clientes.length && clientes[i].getNombre().compareTo(nombre) != 0);
		
		if (i < clientes.length) 
			clientes[i].addPedido(tipoCarga, origen, destino, fechaSolicitud, fechaViaje);
		else
			throw new ENoDisponible();
	}
	
	public void addPedidoViaje(String id, String tipoCarga, Ciudad origen, Ciudad destino, Date fechaSolicitud, Date fechaViaje) throws EParametrosNoValidos, ENoDisponible {
		if (id == null || tipoCarga == null || fechaSolicitud == null || fechaViaje == null)
			throw new EParametrosNoValidos();
		
		int i = -1;
		
		while(++i < viajes.length && viajes[i].getId().compareTo(id) != 0);
		
		if (i < viajes.length) 
			viajes[i].addPedido(tipoCarga, origen, destino, fechaSolicitud, fechaViaje);
		else
			throw new ENoDisponible();
	}
	
	public int busCamion(String id) { // se guarda camiones_1, 2, 3...
		int i = -1;
		while (++i < camiones.length && camiones[i].getId().compareTo(id) != 0);
		
		return (i < camiones.length)? i : -1;
	}
	
	public int busChofer(String nombre) {
		int i = -1;
		while (++i < choferes.length && choferes[i].getNombre().compareTo(nombre) != 0);
		
		return (i < choferes.length)? i : -1;
	}
	
	public int busCliente(String nombre) {
		int i = -1;
		while (++i < clientes.length && clientes[i].getNombre().compareTo(nombre) != 0);
		
		return (i < clientes.length)? i : -1;
	}
	
//	public void cargarTrayectoria()
	
}
