package Principal;

import java.sql.Date;
import java.util.Arrays;

public class Clientes {

	private String cedula, nombres, apellido;
	private int edad;
	private boolean sexo; //true si es Masculino
	private Entrenadores entrenador;
	private Pruebas[] prueba;
	private Rutinas[] rutinas;
	
	public Clientes(String cedula, String nombres, String apellido, int edad, boolean sexo) {
		super();
		this.cedula = cedula;
		this.nombres = nombres;
		this.apellido = apellido;
		this.edad = edad;
		this.sexo = sexo;
		this.prueba = new Pruebas[0];
		this.rutinas = new Rutinas[0];
	}
	
	public String getCedula() {
		return cedula;
	}
	
	public void setCedula(String cedula) {
		this.cedula = cedula;
	}
	
	public String getNombres() {
		return nombres;
	}
	
	public void setNombres(String nombres) {
		this.nombres = nombres;
	}
	
	public String getApellido() {
		return apellido;
	}
	
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	
	public int getEdad() {
		return edad;
	}
	
	public void setEdad(int edad) {
		this.edad = edad;
	}
	
	public boolean isSexo() {
		return sexo;
	}
	
	public void setSexo(boolean sexo) {
		this.sexo = sexo;
	}
	
	public Entrenadores getEntrenador() {
		return entrenador;
	}
	
	public void setEntrenador(Entrenadores entrenador) {
		this.entrenador = entrenador;
	}
	
	public Pruebas[] getPrueba() {
		return prueba;
	}
	
	public void setPrueba(int peso, int altura, int masaMuscular, boolean enfermedadC, boolean hipertension) {
		this.prueba = Arrays.copyOf(this.prueba, this.prueba.length + 1);
		this.prueba[this.prueba.length - 1] = new Pruebas(peso, altura, masaMuscular, enfermedadC, hipertension);
	}
	
	public Rutinas[] getRutinas() {
		return rutinas;
	}
	
	public void setRutinas(Ejercicios ejercicios, Entrenadores entrenador, Date fechaInicio, Date fechaFin) {
		this.rutinas = Arrays.copyOf(this.rutinas, this.rutinas.length + 1);
		this.rutinas[this.rutinas.length - 1] = new Rutinas(ejercicios, entrenador, fechaInicio, fechaFin);
	}
	
	public boolean getEjercicio(String nombre) {
		boolean flag = false;
		for (int i = 0; i < rutinas.length; i++) {
			if (rutinas[i].getEjercicios().getNombre().equals(nombre))
				flag = true;
		}
		return flag;
	}
	
}
