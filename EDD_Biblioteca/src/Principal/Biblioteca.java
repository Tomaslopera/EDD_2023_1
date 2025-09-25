package Principal;
import java.util.*;
import java.util.Arrays;

public class Biblioteca {
	
	private Libro[] libro = new Libro[0];
	private Usuario[] usuario = new Usuario[0];
	private Prestamo[] prestamo = new Prestamo[0];
	
	public Biblioteca() {
		super();
	}
	
	public void addLibro(String titulo, String codigo, String autores, String editorial, int edicion) {
		libro = Arrays.copyOf(libro, libro.length + 1);
		libro[libro.length - 1] = new Libro(titulo, codigo, autores, editorial, edicion);
	}
	
	public void delLibro(String c) throws ENoExiste {
		int i = 0;
		while (i < libro.length) {
			if (c.equals(libro[i].getCodigo())) 
				System.arraycopy(libro, i + 1, libro, i, libro.length - i - 1);
				else 
				i++;
			}
		
		if (i >= libro.length) {
			throw new ENoExiste("No se encontro el libro " + c);
		}
	}
	
	public Libro busLibro(String c) throws ENoExiste { 
		int i = -1;
		
		while (++i < libro.length && libro[i].getCodigo().compareTo(c) != 0);
		
		if (i >= libro.length) {
			throw new ENoExiste("No se encontro el libro " + c);
		}
		
		return libro[i];
	}
	
	public void desLibro(String c) throws ENoExiste{
		int i = 0;
		while (i < libro.length) {
			if(c.substring(1,2).equals(libro[i].getCodigo())) {
				libro[i].setExistencia(false);
				break;
			} else
				i++;
		}
		
		if (i >= libro.length) {
			throw new ENoExiste("No se encontro el ejemplar " + c);
		}
	}
	
	public void modLibro(String titulo, String codigo, String autores, String editorial, int edicion) throws ENoExiste {
		int i = 0;
		while (i < libro.length) {
			if(codigo.equals(libro[i].getCodigo())) {
				libro[i].setTitulo(titulo);
				libro[i].setCodigo(codigo);
				libro[i].setEditorial(editorial);
				libro[i].setAutores(autores);
				libro[i].setEdicion(edicion);
				break;
			} else {
				i++;
			}
		}
		
		if (i >= libro.length) {
			throw new ENoExiste("No se encontro el libro " + codigo);
		}
	}
	 
	public void addEjemplar(String c) { 
		int i = 0;
		while (i < libro.length) {
			if(c.equals(libro[i].getCodigo())) {
				libro[i].addEjemplar();
				break;
			} else
				i++;
		}
	}
	
	public void delEjemplar(String c) throws ENoExiste  {
		int i = 0;
		while (i < libro.length) {
			if(c.equals(libro[i].getCodigo())) {
				libro[i].delEjemplar();
				break;
			} else
				i++;
		}
		
		if (i >= libro.length) {
			throw new ENoExiste("No se encontro el libro " + c);
		}
	}
	
	public void desEjemplar(String c) throws ENoExiste {
		int i = 0;
		while (i < libro.length) {
			if(c.substring(1,2).equals(libro[i].getCodigo())) {
				Ejemplar ejemplar = libro[i].busEjemplar(c);
				ejemplar.setDisponible(false);
				break;
			} else
				i++;
		}
		
		if (i >= libro.length) {
			throw new ENoExiste("No se encontro el ejemplar " + c);
		}
	}
	
	public void modEjemplar(String c, boolean a, boolean b) throws ENoExiste {
		int i = 0;
		while (i < libro.length) {
			if(c.substring(1,2).equals(libro[i].getCodigo())) {
				libro[i].modEjemplarC(c, a, b);
				break;
			} else
				i++;
		}
		
		if (i >= libro.length) {
			throw new ENoExiste("No se encontro el ejemplar " + c);
		}
	}
	
	public void addUsuario(String nombre, String CC, String telefono, String tipo) {
		usuario = Arrays.copyOf(usuario, usuario.length + 1);
		usuario[usuario.length - 1] = new Usuario(nombre, CC, telefono, tipo);
	}
	
	public void delUsuario(String CC) {
		int i = 0;
		while (i < usuario.length) {
			if (CC.equals(usuario[i].getCC())) 
				System.arraycopy(usuario, i + 1, usuario, i, usuario.length - i - 1);
			else 
			 	i++;
		}
	}
	
	public Usuario busUsuario(String CC) throws ENoExiste { 
		int i = -1;
		
		while (++i < usuario.length && usuario[i].getCC().compareTo(CC) != 0);
		
		if (i >= usuario.length) {
			throw new ENoExiste("No se encontro el usuario con CC " + CC);
		}
		
		return usuario[i];
	}
	
	public void modUsuario(String nombre, String CC, String telefono, String tipo) {
		int i = 0;
		while (i < usuario.length) {
			if (CC.equals(usuario[i].getCC())) {
				usuario[i].setNombre(nombre);
				usuario[i].setTelefono(telefono);
				usuario[i].setTipo(tipo);;
			}
		}
	}
	
	public boolean prestamo(String[] codigo, String CC) throws ENoExiste, EPrestamos, EDisponibilidad {
		
		Usuario u = busUsuario(CC);
		Ejemplar[] ejemplar = new Ejemplar[0];
		
		int i = -1;
		
		while (++i < prestamo.length && !(prestamo[i].getUsuario().equals(u)));
		
		if (i != prestamo.length) {
			throw new EPrestamos(u.getNombre() + " tiene prestamos pendientes");
		}
		
		
		for (String c : codigo) {
			
			Libro libro = busLibro(c);
			
			int j = -1;
			
			while (++j < libro.getEjemplares().length && !libro.getEjemplares()[j].isDisponible());
			
			if (j >= libro.getEjemplares().length) {
				throw new EDisponibilidad("No hay ejemplares disponibles para " + libro.getCodigo());
			}
			
			ejemplar = Arrays.copyOf(ejemplar, ejemplar.length+1);
			ejemplar[ejemplar.length - 1] = libro.getEjemplares()[j];
			ejemplar[ejemplar.length - 1].setDisponible(false);
		}
		
		prestamo = Arrays.copyOf(prestamo, prestamo.length+1);
		prestamo[prestamo.length - 1] = new Prestamo(u, ejemplar);;
		prestamo[prestamo.length - 1].setFechaPrestamo(new Date());
		
		return true;
	}
	
	public void devolucion(String CC) throws ENoExiste, EPrestamos {
		
		Usuario usuario = busUsuario(CC);

		int i = -1;	
		
		while (++i < prestamo.length && !(prestamo[i].getUsuario().equals(usuario)));
		
		if (i == prestamo.length) {
			throw new EPrestamos("El usuario no tiene prestamos pendientes");
		}
		
		
		for (Ejemplar ejemplar : prestamo[i].getLibros()) {
			ejemplar.setDisponible(true);
		}
		
		prestamo[i].setFechaDevolucion(new Date ());
		
	}
	
	public void cargarUsuarios() {
		
	}

}
