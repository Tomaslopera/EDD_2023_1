package Principal;

import java.util.Arrays;
import java.util.Date;

public class Aerolinia {
	
	private Aeropuerto[] aeropuertos;
	private Vuelos[] vuelos;
	private Avion[] aviones;
	private Cliente[] clientes;
	private Reserva[] reservas;
	
	public Aerolinia(){
		this.aeropuertos = new Aeropuerto[0];
		this.aviones = new Avion[0];
		this.vuelos = new Vuelos[0];
		this.clientes = new Cliente[0];
		this.reservas = new Reserva[0];
	}
	
	public Aeropuerto[] getAeropuertos() {
		return aeropuertos;
	}

	public void setAeropuertos(Aeropuerto[] aeropuertos) {
		this.aeropuertos = aeropuertos;
	}

	public Vuelos[] getVuelos() {
		return vuelos;
	}

	public void setVuelos(Vuelos[] vuelos) {
		this.vuelos = vuelos;
	}

	public Avion[] getAviones() {
		return aviones;
	}

	public void setAviones(Avion[] aviones) {
		this.aviones = aviones;
	}

	public Cliente[] getClientes() {
		return clientes;
	}

	public void setClientes(Cliente[] clientes) {
		this.clientes = clientes;
	}

	public Reserva[] getReservas() {
		return reservas;
	}

	public void setReservas(Reserva[] reservas) {
		this.reservas = reservas;
	}

	public void addAvion(int eco, int eje) throws EParametroNoValido {
		if (eco <= 0 || eje <= 0)
			throw new EParametroNoValido();
		
		aviones = Arrays.copyOf(aviones, aviones.length + 1);
		aviones[aviones.length - 1] = new Avion(eco, eje);
	}
	
	public void addAvion(int eco, int eje, double impuesto, double precio) throws EParametroNoValido {
		if (eco <= 0 || eje <= 0 || impuesto <= 0 || precio <= 0)
			throw new EParametroNoValido();
		
		aviones = Arrays.copyOf(aviones, aviones.length + 1);
		aviones[aviones.length - 1] = new Avion(eco, eje, impuesto, precio);
	}
	
	public void addCliente(String nombre, String nacionalidad, int millas, Date fechaNacimiento, boolean vIP) throws EParametroNoValido {
		if (nombre == null/* ??? */ || nacionalidad == null || fechaNacimiento == null)
			throw new EParametroNoValido();
		
		clientes = Arrays.copyOf(clientes, clientes.length + 1);
		clientes[clientes.length - 1] = new Cliente(nombre, nacionalidad, millas, fechaNacimiento, vIP);
	}
	
	public void addAeropuerto(String nombre, String ciudad, boolean internacional) throws EParametroNoValido {
		if (nombre == null || ciudad == null)
			throw new EParametroNoValido();
		aeropuertos = Arrays.copyOf(aeropuertos, aeropuertos.length + 1);
		aeropuertos[aeropuertos.length - 1] = new Aeropuerto(nombre, ciudad, internacional);
	}
	
	public void addVuelo(Date fechaS, Date fechaL, Avion avion, Aeropuerto origen, Aeropuerto destino, int millas, double precio) throws EParametroNoValido {
		if (fechaS == null|| fechaL == null || avion == null || origen == null || destino==null || millas<=0 || precio<=0)
			throw new EParametroNoValido();
		vuelos = Arrays.copyOf(vuelos, vuelos.length + 1);
		vuelos[vuelos.length - 1] = new Vuelos(fechaS, fechaL, avion, origen, destino, millas, precio);
	}
	
	public int busAvion(String id) {
		int i = -1;
		while(++i < aviones.length && !(aviones[i].getIdAvion().equals(id)));
		return (i < aviones.length)? i : -1;
	}
	
	public int busClienteID(String id) {
		int i = -1;
		while(++i < clientes.length && !(clientes[i].getIdCliente().equals(id)));
		return (i < clientes.length)? i : -1;
	}
	
	public int busClienteNombre(String nombre) {
		int i = -1;
		while(++i < clientes.length && !(clientes[i].getNombre().equals(nombre)));
		return (i < clientes.length)? i : -1;
	}
	
	public int busAeropuerto(String id) {
		int i = -1;
		while(++i < aeropuertos.length && !(aeropuertos[i].getIdAeropuerto().equals(id)));
		return (i < aeropuertos.length)? i : -1;
	}
	
	public int busVuelo(String id) {
		int i = -1;
		while (++i < vuelos.length && vuelos[i].getIdVuelo().compareTo(id) != 0);
		return (i < vuelos.length)? i : -1;
	}
	
	public void reservaCliente(String idCliente, String numeroV, String clase) throws EParametroNoValido, 
		ENoEncontrado, ENoDisponibilidad{
		if (!clase.toLowerCase().equals("economica") && !clase.toLowerCase().equals("ejecutiva"))
			throw new EParametroNoValido();
		
//		int i = -1;
//		while(++i < clientes.length && clientes[i].getIdCliente().compareTo(idCliente) != 0);
//		if (i >= clientes.length) {
//			throw new EParametroNoValido();
//		}
//		
//		int j = -1;
//		while(++j < vuelos.length && vuelos[j].getIdVuelo().compareTo(numeroV) != 0);
//		if (j >= vuelos.length) {
//			throw new EParametroNoValido();
//		} else if (vuelos[j].getAvion().getCantEco() == 0 && vuelos[j].getAvion().getCantEje() == 0) {
//			throw new EParametroNoValido();
//		}
//		
//		boolean flag = true;
//		if (clase.toLowerCase().equals("economica")) {
//			flag = false;
//		}
		
		int i = busClienteNombre(idCliente);
		if (i == -1) {
			throw new ENoEncontrado("Cliente no encontrado");
		}
		
		int j = busVuelo(numeroV);
		if (j == -1) {
			throw new ENoEncontrado("Vuelo no encontrado");
		}
		
		boolean flag = (clase.toLowerCase().equals("ejecutiva"))? true : false;
		
		int puestos = (flag)? vuelos[j].getAvion().getCantEje() : vuelos[j].getAvion().getCantEje();
		if (puestos <= 0)
			throw new ENoDisponibilidad("No hay puestos disponibles");
		
		reservas = Arrays.copyOf(reservas, reservas.length + 1);
		reservas[reservas.length - 1] = new Reserva(vuelos[j], clientes[i], flag, vuelos[i].getPrecio());
//		clientes[i].setMillas(vuelos[j].getMillas());
		
	}
	
	public String masMillas() {
		int mayor = 0;
		int retorno = 0;
		for (int i = 0; i < clientes.length; i++) {
			if (clientes[i].getMillas() > mayor) {
				mayor = clientes[i].getMillas();
				retorno = i;
			}
		}
		return (retorno != -1 && retorno < clientes.length)? clientes[retorno].getNombre() : null;
	}
	
	

}
