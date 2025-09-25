package Principal;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;

public class Gimnasio {
	
	private Cliente[] clientes;
	private Membresia[] membresias;
	private Empleado[] empleados;
	private Reserva[] reservas;
	private Venta[] ventas;
	private Rutina[] rutinas;
	private Productos[] productos;
	
	// CONSTRUCTOR
	
	public Gimnasio() {
		super();
		this.clientes = new Cliente[0];
		this.membresias = new Membresia[0];
		this.empleados = new Empleado[0];
		this.reservas = new Reserva[0];
		this.ventas = new Venta[0];
		this.rutinas = new Rutina[0];
		this.productos = new Productos[0];
	}

	// GETTERS AND SETTERS

	public Cliente[] getClientes() {
		return clientes;
	}

	public void setClientes(Cliente[] clientes) {
		this.clientes = clientes;
	}

	public Membresia[] getMembresias() {
		return membresias;
	}
	
	public void setMembresias(Membresia[] membresias) {
		this.membresias = membresias;
	}

	public Empleado[] getEmpleados() {
		return empleados;
	}

	public void setEmpleados(Empleado[] empleados) {
		this.empleados = empleados;
	}

	public Reserva[] getReservas() {
		return reservas;
	}

	public void setReservas(Reserva[] reservas) {
		this.reservas = reservas;
	}

	public Venta[] getVentas() {
		return ventas;
	}

	public void setVentas(Venta[] ventas) {
		this.ventas = ventas;
	}

	public Rutina[] getRutinas() {
		return rutinas;
	}

	public void setRutinas(Rutina[] rutinas) {
		this.rutinas = rutinas;
	}
	
	public Productos[] getProductos() {
		return productos;
	}

	public void setProductos(Productos[] productos) {
		this.productos = productos;
	}
	
	// CLIENTE

	public void agregarCliente(String nombre, String cedula, String telefono, String direccion, Membresia membresia) 
			throws EParametrosNoValidos{
		if (nombre == null || cedula == null || telefono == null || telefono.length() != 10 
				|| direccion == null || membresia == null) throw new EParametrosNoValidos();
		clientes = Arrays.copyOf(clientes, clientes.length + 1);
		clientes[clientes.length - 1] = new Cliente(nombre, cedula, telefono, direccion, membresia);
	}
	
	public int buscarCliente(String cedula) {
		int i = 0;
		while(i < clientes.length && !clientes[i].getCedula().equals(cedula)) i++;;
		return (i < clientes.length)? i : -1;
	}
	
	public void modificarMembresiaCliente(String cedula, Membresia membresia) throws ENoEncontrado {
		int i = buscarCliente(cedula);
		if (i == -1) 
			throw new ENoEncontrado("El usuario no se encontró");
		else
			clientes[i].setMembresia(membresia);
	}
	
	// EMPLEADO - SOLO TIENE ACCESO EL ADMIN
	
	public void agregarEmpleadoEntrenador(String nombre, String cedula, String telefono, double sueldo, boolean entPersonal) 
		throws EParametrosNoValidos {
		if (nombre == null || cedula == null || telefono == null || 
				telefono.length() != 10 || sueldo < 0) throw new EParametrosNoValidos();
		empleados = Arrays.copyOf(empleados, empleados.length + 1);
		empleados[empleados.length - 1] = new Entrenador(nombre, cedula, telefono, sueldo, entPersonal);
	}
	
	public void agregarEmpleadoRecepcionista(String nombre, String cedula, String telefono, double sueldo) 
			throws EParametrosNoValidos{
		if (nombre == null || cedula == null || telefono == null || 
				telefono.length() != 10 || sueldo <= 0) throw new EParametrosNoValidos();
		empleados = Arrays.copyOf(empleados, empleados.length + 1);
		empleados[empleados.length - 1] = new Recepcionista(nombre, cedula, telefono, sueldo);
	}
	
	public int buscarEmpleado(String nombre) {
		int i = 0;
		while (i < empleados.length && !empleados[i].getNombre().equals(nombre)) i++;
		return (i < empleados.length)? i : -1; 
	}
	
	public void modificarSueldoEmpleado(String nombre, double sueldoNuevo) throws ENoEncontrado {
		int i = buscarEmpleado(nombre);
		if (i == -1) 
			throw new ENoEncontrado("El empleado no se encontró");
		else 
			empleados[i].setSueldo(sueldoNuevo);
	}

	public Entrenador[] retornoEntrenadores() throws ENoEncontrado {
		Entrenador[] retorno = new Entrenador[0];
		for (int i = 0; i < empleados.length; i++) {
			if (empleados[i] instanceof Entrenador) {
				retorno = Arrays.copyOf(retorno, retorno.length + 1);
				retorno[retorno.length - 1] = (Entrenador) empleados[i];
			}
		}
		if (retorno.length == 0)
			throw new ENoEncontrado("No se encontraron entrenadores");
		else
			return retorno;
	}
	
	// MEMBRESIA - SOLO TIENE ACCESO EL ADMIN
	
	public void agregarMembresiaEstandar(String nombre, double precio, int cantReservas) throws EParametrosNoValidos {
		if (nombre == null || precio <= 0 || cantReservas < 0) throw new EParametrosNoValidos();
		membresias = Arrays.copyOf(membresias, membresias.length + 1);
		membresias[membresias.length - 1] = new MembresiaEstandar(nombre, precio, cantReservas);
	}
	
	public void agregarMembresiaPlus(String nombre, double precio, int cantReservas, int cantServicios)
			throws EParametrosNoValidos{
		if (nombre == null || precio <= 0 || cantReservas < 0 || cantServicios < 0) throw new EParametrosNoValidos();
		membresias = Arrays.copyOf(membresias, membresias.length + 1);
		membresias[membresias.length - 1] = new MembresiaPlus(nombre, precio, cantReservas, cantServicios);
	}
	
	public int buscarMembresia(String nombre) {
		int i = 0;
		while (i < membresias.length && !membresias[i].getNombre().equals(nombre)) i++;
		return (i < membresias.length)? i : -1;
	}
	
	// PRODUCTOS
	
	public void agregarProducto(String nombre, Categorias categoria, double precio, int cantidad) 
			throws EParametrosNoValidos {
		if (nombre == null || precio <= 0 || cantidad <= 0) throw new EParametrosNoValidos();
		productos = Arrays.copyOf(productos, productos.length + 1);
		productos[productos.length - 1] = new Productos(nombre, categoria, precio, cantidad);
	}

	public int buscarProductoNombre(String nombre) {
		int i = 0;
		while(i < productos.length && productos[i].getNombre().compareTo(nombre) !=0) i++;
		return (i < productos.length)? i : -1;
	}
	
	public void modificarProducto(String nombre, double precio, int cantidad) throws ENoEncontrado {
		int i = buscarProductoNombre(nombre);
		if (i == -1)
			throw new ENoEncontrado("El producto no se encontró");
		else
			productos[i].setNombre(nombre);
			productos[i].setPrecio(precio);
			productos[i].setCantidad(cantidad);
	}
	
	public Categorias retornoCategoria(String categoria) {
		return Categorias.valueOf(categoria.toUpperCase());
	}
	
	// RUTINAS
	
	public void agregarRutina(String nombre, Entrenador entrenador, LocalDate[] fecha, int cupo) throws EParametrosNoValidos{
		if (nombre == null || entrenador == null || fecha == null ||  cupo < 0) throw new EParametrosNoValidos();
		rutinas = Arrays.copyOf(rutinas, rutinas.length + 1);
		rutinas[rutinas.length - 1] = new Rutina(nombre, entrenador, fecha, cupo);
	}
	
	public int buscarRutina(String nombre) {
		int i = 0;
		while(i < rutinas.length && !rutinas[i].getNombre().equals(nombre)) i++;
		return (i < rutinas.length)? i : -1;
	}
	
	public void modificarRutina(String nombre, Entrenador entrenador, LocalDate[] fecha, int cupo) throws ENoEncontrado{
		int i = buscarRutina(nombre);
		if (i == -1)
			throw new ENoEncontrado("La rutina no se encontro");
		else
			rutinas[i].setEntrenador(entrenador);
			rutinas[i].setFecha(fecha);
			rutinas[i].setCupo(cupo);
	}
	
	public LocalDate[] agregarFechas(int cantidad, DayOfWeek diaSemana) {
	    LocalDate[] fechas = new LocalDate[cantidad];
	    LocalDate fechaActual = LocalDate.now();
	    
	    int diasDiferencia = diaSemana.getValue() - fechaActual.getDayOfWeek().getValue();
	    if (diasDiferencia < 0) 
	        diasDiferencia += 7;
	    
	    for (int i = 0; i < cantidad; i++) {
	        fechas[i] = fechaActual.plusDays(diasDiferencia);
	        fechaActual = fechaActual.plusWeeks(1);
	    }
	    
	    return fechas;
	}
	
	//VENTAS
	
	public void agregarVentasMembresia(Cliente cliente, Membresia membresia) throws EParametrosNoValidos {
		if (cliente == null || membresia == null) throw new EParametrosNoValidos();
		Date date = new Date();
		ventas = Arrays.copyOf(ventas, ventas.length + 1);
		ventas[ventas.length - 1] = new Venta(cliente, membresia, date);
	}
	
	public void agregarVentasProductos(Cliente cliente, String nombre, int cantidad) throws EParametrosNoValidos, ENoEncontrado {
		if (nombre == null || cantidad == 0) throw new EParametrosNoValidos();
		if (productos[buscarProductoNombre(nombre)].getCantidad() <= 0) throw new ENoEncontrado("El producto esta agotado");
		if (cantidad > productos[buscarProductoNombre(nombre)].getCantidad()) throw new ENoEncontrado("El producto esta agotado o se esta pidiendo mas de la cantidad disponible");
		int j = productos[buscarProductoNombre(nombre)].getCantidad();
		productos[buscarProductoNombre(nombre)].setCantidad(j-cantidad);
		if (cliente.getMembresia() instanceof MembresiaPlus && 
				((MembresiaPlus) cliente.getMembresia()).getCantServicios() > cantidad) {
			((MembresiaPlus) cliente.getMembresia()).setCantServicios(((MembresiaPlus) cliente.getMembresia()).getCantServicios() - cantidad);
		}
		Date date = new Date();
		ventas = Arrays.copyOf(ventas, ventas.length + 1);
		ventas[ventas.length - 1] = new Venta(cliente,productos[buscarProductoNombre(nombre)], cantidad, date);
	}
	
	//RESERVAS
	
	public void agregarReserva(Rutina rutina, Cliente cliente, LocalDate date) throws EParametrosNoValidos, ENoDisponible {
		if (rutina == null || cliente == null || date == null) throw new EParametrosNoValidos();
		if(cliente.getMembresia().getCantReservas() <= 0) throw new ENoDisponible("Ya no tiene reservas disponibles");
		if(rutina.getCupo() <= 0) throw new ENoDisponible("Ya el cupo de la rutina esta lleno");
			reservas = Arrays.copyOf(reservas, reservas.length + 1);
			reservas[reservas.length - 1] = new Reserva(rutina, cliente, date);
			int j = cliente.getMembresia().getCantReservas();
			cliente.getMembresia().setCantReservas(j-1);
			rutina.setCupo(rutina.getCupo()-1);
	}
	
	public Reserva[] buscarClienteReserva(String cc) throws ENoEncontrado {
		Reserva[] retorno = new Reserva[0];
		int i = buscarCliente(cc);
		if (i != -1) {
			for (int j = 0; j < reservas.length; j++) {
				if (reservas[j].getCliente().getCedula().equals(clientes[i].getCedula())) {
					retorno = Arrays.copyOf(retorno, retorno.length + 1);
					retorno[retorno.length - 1] = reservas[j];
				}
			}
			if (retorno.length == 0) 
				throw new ENoEncontrado("El cliente no tiene reservas");
			else
				return retorno;
		} else {
			throw new ENoEncontrado("El cliente no se encontró");
		}
	}
	
	//FICHEROS
	
	//CLIENTES
	
	public void escribirClientes(String address) throws IOException {
		for (int i = 0; i < clientes.length; i++) {
			clientes[i].escribirCliente(address + "/" + i+ ".cli");
		}
	}
	
	public void leerClientes(String address) throws IOException, ClassNotFoundException{
		File f = new File(address);
		File[] listaF = f.listFiles(new Filtro(".cli"));
		clientes = new Cliente[listaF.length];
		for (int i = 0; i < listaF.length; i++) {
			FileInputStream in = new FileInputStream(listaF[i]);
			ObjectInputStream o = new ObjectInputStream(in);
			clientes[i] = (Cliente)o.readObject();
			o.close();
			in.close();
		}
	}
	
	//MEMBRESIAS
	
	public void escribirMembresias(String address) throws IOException {
		for (int i = 0; i < membresias.length; i++) {
			membresias[i].escribirMembresia(address + "/" + i+ ".mem");
		}
	}
	
	public void leerMembresias(String address) throws IOException, ClassNotFoundException{
		File f = new File(address);
		File[] listaF = f.listFiles(new Filtro(".mem"));
		membresias = new Membresia[listaF.length];
		for (int i = 0; i < listaF.length; i++) {
			FileInputStream in = new FileInputStream(listaF[i]);
			ObjectInputStream o = new ObjectInputStream(in);
			membresias[i] = (Membresia)o.readObject();
			o.close();
			in.close();
		}
	}
	
	//EMPLEADOS
	
	public void escribirEmpleados(String address) throws IOException {
		for (int i = 0; i < empleados.length; i++) {
			empleados[i].escribirEmpleado(address + "/" + i+ ".emp");
		}
	}
	
	public void leerEmpleados(String address) throws IOException, ClassNotFoundException{
		File f = new File(address);
		File[] listaF = f.listFiles(new Filtro(".emp"));
		empleados = new Empleado[listaF.length];
		for (int i = 0; i < listaF.length; i++) {
			FileInputStream in = new FileInputStream(listaF[i]);
			ObjectInputStream o = new ObjectInputStream(in);
			empleados[i] = (Empleado)o.readObject();
			o.close();
			in.close();
		}
	}

	//RESERVAS
	
	public void escribirReservas(String address) throws IOException {
		for (int i = 0; i < reservas.length; i++) {
			reservas[i].escribirReserva(address + "/" + i+ ".res");
		}
	}
	
	public void leerReservas(String address) throws IOException, ClassNotFoundException{
		File f = new File(address);
		File[] listaF = f.listFiles(new Filtro(".res"));
		reservas = new Reserva[listaF.length];
		for (int i = 0; i < listaF.length; i++) {
			FileInputStream in = new FileInputStream(listaF[i]);
			ObjectInputStream o = new ObjectInputStream(in);
			reservas[i] = (Reserva)o.readObject();
			o.close();
			in.close();
		}
	}

	//VENTAS
	
	public void escribirVentas(String address) throws IOException {
		for (int i = 0; i < ventas.length; i++) {
			ventas[i].escribirVenta(address + "/" + i+ ".ven");
		}
	}
	
	public void leerVentas(String address) throws IOException, ClassNotFoundException{
		File f = new File(address);
		File[] listaF = f.listFiles(new Filtro(".ven"));
		ventas = new Venta[listaF.length];
		for (int i = 0; i < listaF.length; i++) {
			FileInputStream in = new FileInputStream(listaF[i]);
			ObjectInputStream o = new ObjectInputStream(in);
			ventas[i] = (Venta)o.readObject();
			o.close();
			in.close();
		}
	}
	
	//RUTINAS
	
	public void escribirRutinas(String address) throws IOException {
		for (int i = 0; i < rutinas.length; i++) {
			rutinas[i].escribirRutina(address + "/" + i+ ".rut");
		}
	}
	
	public void leerRutinas(String address) throws IOException, ClassNotFoundException{
		File f = new File(address);
		File[] listaF = f.listFiles(new Filtro(".rut"));
		rutinas = new Rutina[listaF.length];
		for (int i = 0; i < listaF.length; i++) {
			FileInputStream in = new FileInputStream(listaF[i]);
			ObjectInputStream o = new ObjectInputStream(in);
			rutinas[i] = (Rutina)o.readObject();
			o.close();
			in.close();
		}
	}
	
	//PRODUCTOS
	
	public void escribirProductos(String address) throws IOException {
		for (int i = 0; i < productos.length; i++) {
			productos[i].escribirProducto(address + "/" + i+ ".pro");
		}
	}
	
	public void leerProductos(String address) throws IOException, ClassNotFoundException{
		File f = new File(address);
		File[] listaF = f.listFiles(new Filtro(".pro"));
		this.productos = new Productos[listaF.length];
		for (int i = 0; i < listaF.length; i++) {
			FileInputStream in = new FileInputStream(listaF[i]);
			ObjectInputStream o = new ObjectInputStream(in);
			this.productos[i] = (Productos)o.readObject();
			o.close();
			in.close();
		}
	}
	
}
