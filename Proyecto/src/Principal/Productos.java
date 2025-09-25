package Principal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

enum Categorias{SUPLEMENTO, ROPA, INDUMENTARIA};

public class Productos implements Serializable{
	
	private String id;
	private String nombre;
	private Categorias categoria;
	private double precio;
	private int cantidad;
	private boolean activo;
	
	public Productos(String nombre, Categorias categoria, double precio, int cantidad) {
		super();
		this.nombre = nombre;
		this.categoria = categoria;
		this.precio = precio;
		this.cantidad = cantidad;
		setActivo(true);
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

	public Categorias getCategoria() {
		return categoria;
	}

	public void setCategoria(Categorias categoria) {
		this.categoria = categoria;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	
	public void escribirProducto(String address) throws IOException{
	     FileOutputStream f = new FileOutputStream(address);
	     ObjectOutputStream o = new ObjectOutputStream(f);
	     o.writeObject(this);
	     o.close();
	     f.close();
	}
	
	public void leerProducto(File f) throws IOException, ClassNotFoundException{
		FileInputStream in = new FileInputStream(f);
		ObjectInputStream o = new ObjectInputStream(in);
		Productos pro = (Productos)o.readObject();
		
		this.nombre = pro.getNombre();
		this.categoria = pro.getCategoria();
		this.precio = pro.getPrecio();
		this.cantidad = pro.getCantidad();
		this.id = pro.getId();
		
		o.close();
		in.close();
	}

	public Categorias retornoCategoria(String categoria) {
		return Categorias.valueOf(categoria.toUpperCase());
	}

	public boolean isActivo() {
		return activo;
	}

	public void setActivo(boolean activo) {
		if (cantidad == 0)
			this.activo = false;
		else
			this.activo = activo;
	}
}
