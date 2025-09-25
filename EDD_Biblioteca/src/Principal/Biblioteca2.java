package Principal;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Date;

public class Biblioteca2 { //Profe
	
	private Libro[] libro;
	private Usuario[] usuario;
	private Prestamo[] prestamo;
	
	
	public Biblioteca2() {
		this.libro = new Libro[0];
		this.usuario = new Usuario[0];
		this.prestamo = new Prestamo[0];
	}
	
	
	
	public void addLibro(String tipo, String codigo, String autores, String editorial, int edicion) {
		libro = Arrays.copyOf(libro, libro.length + 1);
		libro[libro.length - 1] = new Libro(tipo, codigo, autores, editorial, edicion);
	}

	
	
	public Usuario addUsuario(String nombre, String CC, String telefono, String tipo) {
		Usuario usuario1 = new Usuario(nombre, CC, telefono, tipo);
		
		usuario = Arrays.copyOf(usuario, usuario.length + 1);
		usuario[usuario.length - 1] = usuario1;
		
		return usuario1;
	}
	
	
	
	public int busUsuario(String CC) throws EDisponibilidad{
		int i = -1;
		
		while (++i < usuario.length && usuario[i].getCC() != CC);
			if (i == usuario.length)
				throw new EDisponibilidad("El usuario no se ha creado");
			else 
				return i;
	}
	
	
	
	public int busLibroTitulo(String titulo){
		int i = -1;
		
		while (++i < libro.length && libro[i].getTitulo().compareTo(titulo) != 0);
			return (i < libro.length)? i : -1;
	}
	
	
	
	public int busLibroCodigo(String codigo){
		int i = -1;
		
		while (++i < libro.length && libro[i].getCodigo().compareTo(codigo) != 0);
			return (i < libro.length)? i : -1;
	}
	
	
	
	public String codigoTitulo(String titulo) throws EDisponibilidad {
		if (libro.length == 1) {
			return null;
		}
		int i = -1;
		while (++i < libro.length && libro[i].getTitulo().compareTo(titulo) != 0);
		if (i == libro.length)
			throw new EDisponibilidad("El libro no se ha creado");
		else 
			return libro[i].getCodigo();
	}
	
	
	
	public String addEjemplar(String codigo) {
		int i = busLibroCodigo(codigo);
		Libro l = libro[i];
		return l.addEjemplar1();
	}
	
	
	
	public Ejemplar getEjemDisponible(String titulo) /* throws EDisponibilidad */ {
		int i = busLibroTitulo(titulo);
		
		if (i != 1) {
			Ejemplar ejem = libro[i].getEjemplarDisponible();
			return ejem;
		} else {
//			throw new EDisponibilidad("No hay disponibilidad");
			return null;
		}
	}
	
	
	
	public void addPrestamo(String CC, String[] libros) throws EPrestamos, EDisponibilidad, NullParameter, EError{
		
		if (CC.equals(null) || libros.equals(null)) {
			throw new NullParameter();
		}
		
		Ejemplar[] ejemplar = new Ejemplar[0];
		
		for(int i = 0; i < libro.length; i++) {
//			try {
				
				Ejemplar e = libro[i].getEjemplarDisponible();
				ejemplar = Arrays.copyOf(ejemplar, ejemplar.length + 1);
				ejemplar[ejemplar.length - 1] = e;
				e.setDisponible(false);
				
//			} catch (EDisponibilidad e) {
//				
//			}
		}
		
		if (ejemplar.length == 0) {
			throw new EError();
		}
		
		prestamo = Arrays.copyOf(prestamo, prestamo.length+1);
		prestamo[prestamo.length - 1] = new Prestamo(usuario[busUsuario(CC)], ejemplar);
		
	}
	
	
	
	public Prestamo prestamo(String CC, String[] libros) throws EPrestamos, EDisponibilidad, NullParameter, EError{
		
		if (CC.equals(null) || libros.equals(null)) {
			throw new NullParameter();
		}
		
		Ejemplar[] ejemplar = new Ejemplar[0];
		
		for(int i = 0; i < libro.length; i++) {
				
			Ejemplar e = libro[i].getEjemplarDisponible();
			ejemplar = Arrays.copyOf(ejemplar, ejemplar.length + 1);
			ejemplar[ejemplar.length - 1] = e;
			e.setDisponible(false);

		}
		
		if (ejemplar.length == 0) {
			throw new EError();
		}
		
		Prestamo p = new Prestamo(usuario[busUsuario(CC)], ejemplar);
		
		prestamo = Arrays.copyOf(prestamo, prestamo.length+1);
		prestamo[prestamo.length - 1] = p;
		
		return p;
		
	}
	
	public void devolucionEjemplar(String ejem) throws ENoExiste, EPrestamos {
		
		int i = -1;
		int j;
		boolean flag = true;
		
		while (flag && ++i < prestamo.length) {
			j = -1;
			while(flag && ++j < prestamo[i].getLibros().length) {
				if(prestamo[i].getLibros()[j].getCodigo().compareTo(ejem) == 0) {
					flag = false;
				}
			}
		}
		
		if(!flag) {
			System.out.println("No se encontró ningún prestamo");
		}
		
		
		for (Ejemplar ejemplar : prestamo[i].getLibros()) {
			ejemplar.setDisponible(true);
		}
		
		prestamo[i].setFechaDevolucion(new Date ());
		
	}
	
	public void escribirUsuarios(String address) throws IOException {
		FileOutputStream f = new FileOutputStream(address);
		ObjectOutputStream o = new ObjectOutputStream(f);
		
		for (Usuario u : usuario) {
			o.writeObject(u);
		}
		
		o.close();
		f.close();
	}
	
	
	
	public void escribirLibros(String address) throws IOException {
		FileOutputStream f = new FileOutputStream(address);
		ObjectOutputStream o = new ObjectOutputStream(f);
		
		for (Libro l : libro) {
			o.writeObject(l);
		}
		
		o.close();
		f.close();
	}
	
	public void escribirPrestamos(String address) throws IOException {
		FileOutputStream f = new FileOutputStream(address);
		ObjectOutputStream o = new ObjectOutputStream(f);
		
		for (Prestamo p : prestamo) {
			o.writeObject(p);
		}
		
		o.close();
		f.close();
	}
	
	public void leerUsuario(String address) throws IOException, ClassNotFoundException {
		File f = new File(address);
		File[] listaF = f.listFiles(new Filtro(".usu"));
		usuario = new Usuario[listaF.length];
		
		for (int i = 0; i < listaF.length; i++) {
			FileInputStream in = new FileInputStream(f);
			ObjectInputStream o = new ObjectInputStream(in);
			usuario[i] = (Usuario)o.readObject();
			o.close();
			in.close();
		}
	}
	
	public void leerLibro(String address) throws IOException, ClassNotFoundException {
		File f = new File(address);
		File[] listaF = f.listFiles(new Filtro(".lib"));
		libro = new Libro[listaF.length];
		
		for (int i = 0; i < listaF.length; i++) {
			FileInputStream in = new FileInputStream(f);
			ObjectInputStream o = new ObjectInputStream(in);
			libro[i] = (Libro)o.readObject();
			o.close();
			in.close();
		}
	}
	
	public void leerPrestamo(String address) throws IOException, ClassNotFoundException {
		File f = new File(address);
		File[] listaF = f.listFiles(new Filtro(".pre"));
		prestamo = new Prestamo[listaF.length];
		
		for (int i = 0; i < listaF.length; i++) {
			FileInputStream in = new FileInputStream(f);
			ObjectInputStream o = new ObjectInputStream(in);
			prestamo[i] = (Prestamo)o.readObject();
			o.close();
			in.close();
		}
	}
}
