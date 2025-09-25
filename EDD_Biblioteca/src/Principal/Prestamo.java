package Principal;
import java.util.*;

public class Prestamo {
	
	private Usuario usuario;
	private Ejemplar[] libros;
	private Date fechaPrestamo;
	private Date fechaDevolucion;
	
	public Prestamo(Usuario usuario, Ejemplar[] libros) {
		super();
		this.usuario = usuario;
		this.libros = libros;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public Ejemplar[] getLibros() {
		return libros;
	}

	public void setLibros(Ejemplar[] libros) {
		this.libros = libros;
	}

	public Date getFechaPrestamo() {
		return fechaPrestamo;
	}

	public void setFechaPrestamo(Date fechaPrestamo) {
		this.fechaPrestamo = fechaPrestamo;
	}

	public Date getFechaDevolucion() {
		return fechaDevolucion;
	}

	public void setFechaDevolucion(Date fechaDevolucion) {
		this.fechaDevolucion = fechaDevolucion;
	}

	@Override
	public String toString() {
		return "Prestamo [usuario=" + usuario + ", libros=" + Arrays.toString(libros) + ", fechaPrestamo="
				+ fechaPrestamo + ", fechaDevolucion=" + fechaDevolucion + "]";
	}
	
	
	
}
