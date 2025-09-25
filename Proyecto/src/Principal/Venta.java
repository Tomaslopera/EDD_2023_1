package Principal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Date;

public class Venta implements Serializable{

	private Membresia membresia;
	private Productos productos;
	private Cliente cliente;
	private Date fechaCompra;
	private int cantidad;
	
	public Venta(Cliente cliente, Membresia membresia, Date fechaCompra) {
		this.cliente = cliente;
		this.membresia = membresia;
		this.fechaCompra = fechaCompra;
	}
	
	public Venta(Cliente cliente, Productos productos, int cantidad, Date fechaCompra) {
		this.cliente = cliente;
		this.productos = productos;
		this.fechaCompra = fechaCompra;
		this.cantidad = cantidad;
	}

	public Membresia getMembresia() {
		return membresia;
	}

	public void setMembresia(Membresia membresia) {
		this.membresia = membresia;
	}

	public Productos getProductos() {
		return productos;
	}

	public void setProductos(Productos productos) {
		this.productos = productos;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Date getFechaCompra() {
		return fechaCompra;
	}

	public void setFechaCompra(Date fechaCompra) {
		this.fechaCompra = fechaCompra;
	}
	
	public int getCantidad() {
		return cantidad;
	}
	
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	
	public void escribirVenta(String address) throws IOException{
	     FileOutputStream f = new FileOutputStream(address);
	     ObjectOutputStream o = new ObjectOutputStream(f);
	     o.writeObject(this);
	     o.close();
	     f.close();
	     
	     
	}
	
	public void leerVenta(File f) throws IOException, ClassNotFoundException{
		FileInputStream in = new FileInputStream(f);
		ObjectInputStream o = new ObjectInputStream(in);
		Venta ven = (Venta)o.readObject();
		
		this.cliente =ven.getCliente();
		this.membresia = ven.getMembresia();
		this.productos = ven.getProductos();
		this.cantidad = ven.getCantidad();
		this.fechaCompra = ven.getFechaCompra();
		
		o.close();
		in.close();
	}
	
	
}
