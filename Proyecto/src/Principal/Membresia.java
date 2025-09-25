package Principal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Membresia implements Serializable{
	
	private String nombre;
	private double precio;
	private int cantReservas;
	
	public Membresia(String nombre, double precio, int cantReservas) {
		super();
		this.nombre = nombre;
		this.precio = precio;
		this.cantReservas = cantReservas;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getCantReservas() {
		return cantReservas;
	}

	public void setCantReservas(int cantReservas) {
		this.cantReservas = cantReservas;
	}
	
	public void escribirMembresia(String address) throws IOException{
	     FileOutputStream f = new FileOutputStream(address);
	     ObjectOutputStream o = new ObjectOutputStream(f);
	     o.writeObject(this);
	     o.close();
	     f.close();
	}
	
	public void leerMembresia(File f) throws IOException, ClassNotFoundException{
		FileInputStream in = new FileInputStream(f);
		ObjectInputStream o = new ObjectInputStream(in);
		Membresia mem = (Membresia)o.readObject();
		
		this.precio=mem.getPrecio();
		this.nombre = mem.getNombre();
		this.cantReservas = mem.getCantReservas();
		
		o.close();
		in.close();
	}

	
}
