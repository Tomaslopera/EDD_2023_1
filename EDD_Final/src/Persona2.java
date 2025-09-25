import java.util.Date;

public class Persona2 implements Comparable<Persona2>{
	
	private String nombre;
	private int edad;
	private boolean fisico;
	private boolean embarazada;
	
	public static int contador = 0;

	public Persona2(String nombre, int edad, boolean fisico, boolean emabrazada) {
		super();
		contador++;
		this.nombre = nombre;
		this.edad = edad;
		this.fisico = fisico;
		this.embarazada = embarazada;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public boolean isFisico() {
		return fisico;
	}

	public void setFisico(boolean fisico) {
		this.fisico = fisico;
	}

	public boolean isEmbarazada() {
		return embarazada;
	}

	public void setEmbarazada(boolean embarazada) {
		this.embarazada = embarazada;
	}

	@Override
	public int compareTo(Persona2 o) {
		// TODO Auto-generated method stub
//		return nombre.compareTo(o.getNombre());  Ordenar por nombres
//		return edad - o.getEdad();  Ordenar por edades
		return (nombre.compareTo(o.getNombre()) == 0)? edad - o.getEdad() : nombre.compareTo(o.getNombre()); // Ordenar por nombre y edad
	}

	@Override
	public String toString() {
		return "Nombre: " + nombre + ", Edad:" + edad;
	}
	
	
	
	
}