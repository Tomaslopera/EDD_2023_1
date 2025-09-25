package Principal;

import java.util.Arrays;

public class Libro {

	private String titulo;
	private String codigo;
	private String autores;
	private String editorial;
	private int edicion;
	private Ejemplar[] ejemplares = new Ejemplar[0];
	private int cantDisponible;
	private boolean existencia;
	private int i = 0;
	
	public Libro(String titulo, String codigo, String autores, String editorial, int edicion) {
		super();
		this.titulo = titulo;
		this.codigo = codigo;
		this.autores = autores;
		this.editorial = editorial;
		this.edicion = edicion;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getAutores() {
		return autores;
	}

	public void setAutores(String autores) {
		this.autores = autores;
	}

	public String getEditorial() {
		return editorial;
	}

	public void setEditorial(String editorial) {
		this.editorial = editorial;
	}

	public int getEdicion() {
		return edicion;
	}

	public void setEdicion(int edicion) {
		this.edicion = edicion;
	}

	public Ejemplar[] getEjemplares() {
		return ejemplares;
	}

	public void setEjemplares(Ejemplar[] ejemplares) {
		this.ejemplares = ejemplares;
	}

	public int getCantDisponible() {
		return cantDisponible;
	}

	public void setCantDisponible(int cantDisponible) {
		this.cantDisponible = cantDisponible;
	}

	public boolean isExistencia() {
		return existencia;
	}

	public void setExistencia(boolean existencia) {
		this.existencia = existencia;
	}
	

	public void addEjemplar() {
		ejemplares = Arrays.copyOf(ejemplares, ejemplares.length + 1);
		ejemplares[ejemplares.length - 1] = new Ejemplar(codigo.concat("_" + ejemplares.length), true, true);
		cantDisponible++;
	}
	
	public String addEjemplar1() {
		i++;
		
		if (ejemplares == null) {
			ejemplares = new Ejemplar[1];
		} else {
			ejemplares = Arrays.copyOf(ejemplares, ejemplares.length + 1);
		}
		ejemplares[ejemplares.length - 1] = new Ejemplar(codigo + (i), true, true);
		
		return codigo + i;
	}
	
	
	public Ejemplar getEjemplarDisponible() /* throws EDisponibilidad */ {
		int i = 0;
		while (i < ejemplares.length && ejemplares[i].isDisponible() == false) {
			i++;
		}
		
		if (i < ejemplares.length) {
			return ejemplares[i];
		} else {
//			throw new EDisponibilidad("No se encontro el ejemplar");
			return null;
		}
	}
	
	
	
	public void delEjemplar() {
		Ejemplar[] nuevoArray = new Ejemplar[ejemplares.length - 1];
		System.arraycopy(ejemplares, 0, nuevoArray, 0, ejemplares.length - 1);
		ejemplares = nuevoArray;
		cantDisponible--;
	}
	
	public Ejemplar busEjemplar(String c) throws ENoExiste{
		int i = -1;
		
		while (++i < ejemplares.length && ejemplares[i].getCodigo().compareTo(c) != 0);
		
		if (i >= ejemplares.length) {
			throw new ENoExiste("No se encontro el ejemplar " + c);
		}
		
		return ejemplares[i];
	}
	
	public void modEjemplarC(String c, boolean a, boolean b) {
		for (int i = 0; i < ejemplares.length; i++) {
			ejemplares[i].setCodigo(c.concat("_" + (i +1)));
			ejemplares[i].setDisponible(a);
			ejemplares[i].setExistencia(b);
		}
	}
	
}
