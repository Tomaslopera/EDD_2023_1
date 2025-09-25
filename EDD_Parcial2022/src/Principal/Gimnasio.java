package Principal;

import java.sql.Date;
import java.util.Arrays;

public class Gimnasio {
	
	private Clientes[] clientes;
	private Entrenadores[] entrenadores;
	private Ejercicios[] ejercicios;
	private Rutinas[] rutinas;
	
	public void Gimnasio() {
		clientes = new Clientes[0];
		entrenadores = new Entrenadores[0];
		ejercicios = new Ejercicios[0];
		rutinas = new Rutinas[0];
	}

	public Clientes[] getClientes() {
		return clientes;
	}

	public void setClientes(Clientes[] clientes) {
		this.clientes = clientes;
	}

	public Entrenadores[] getEntrenadores() {
		return entrenadores;
	}

	public void setEntrenadores(Entrenadores[] entrenadores) {
		this.entrenadores = entrenadores;
	}

	public Ejercicios[] getEjercicios() {
		return ejercicios;
	}

	public void setEjercicios(Ejercicios[] ejercicios) {
		this.ejercicios = ejercicios;
	}

	public Rutinas[] getRutinas() {
		return rutinas;
	}

	public void setRutinas(Rutinas[] rutinas) {
		this.rutinas = rutinas;
	}
	
	
	public void addCliente(String cedula, String nombres, String apellido, int edad, boolean sexo
			, int peso, int altura, int masaMuscular, boolean enfermedadC, boolean hipertension) throws EParametrosNoValidos {
		if (cedula == null || nombres == null || apellido == null || edad < 1
				|| peso > 0 || altura > 0 || masaMuscular > 0) throw new EParametrosNoValidos();
		clientes = Arrays.copyOf(clientes, clientes.length + 1);
		clientes[clientes.length - 1] = new Clientes(cedula, nombres, apellido, edad, sexo);
		clientes[clientes.length - 1].setPrueba(peso, altura, masaMuscular, enfermedadC, hipertension);
	}
	
	public void addEntrenador(String cedula, String nombres, String apellido) throws EParametrosNoValidos {
		if (cedula == null || nombres == null || apellido == null) throw new EParametrosNoValidos();
		entrenadores = Arrays.copyOf(entrenadores, entrenadores.length + 1);
		entrenadores[entrenadores.length - 1] = new Entrenadores(cedula, nombres, apellido);
	}
	
	public void addEjercicio(String nombre, String descripcion, String categoria) throws EParametrosNoValidos {
		if (nombre == null || descripcion == null || categoria == null) throw new EParametrosNoValidos();
		ejercicios = Arrays.copyOf(ejercicios, ejercicios.length + 1);
		ejercicios[ejercicios.length - 1] = new Ejercicios(nombre, descripcion, categoria);
	}
	
	public int buscarCliente(String nombre){
		int i = -1;
		while(++i < clientes.length && !(clientes[i].getNombres().equals(nombre)));
		if (i != -1)
			return i;
		else
			return -1;
	}
	
	public int buscarEntrenador(String nombre) {
		int i = -1;
		while(++i < entrenadores.length && !(entrenadores[i].getNombres().equals(nombre)));
		if (i != -1)
			return i;
		else
			return -1;
	}
	
	public int buscarEjercicio(String nombre) {
		int i = -1;
		while(++i < ejercicios.length && !(ejercicios[i].getNombre().equals(nombre)));
		if (i != -1)
			return i;
		else
			return -1;
	}
	
	public void asignarEntrenador(String nombre, Entrenadores entrenador) throws ENoEncontrado{
		int i = buscarCliente(nombre);
		if (i != -1) {
			clientes[i].setEntrenador(entrenador);
			entrenador.setCliente(clientes[i]);
		}
		else
			throw new ENoEncontrado();
	}
	
	public void asignarRutina(String nombre, Ejercicios ejercicios, Date fechaInicio, Date fechaFin, Entrenadores entrenador) throws ENoEncontrado {
		int i = buscarCliente(nombre);
		if (i != -1) 
			clientes[i].setRutinas(ejercicios, entrenador, fechaInicio, fechaFin);
		else
			throw new ENoEncontrado();
	}
	
	public void adicionarMedidasMes(String nombre, int peso, int masaMuscular) throws ENoEncontrado{
		int i = buscarCliente(nombre);
		if (i != -1) 
			clientes[i].setPrueba(peso, clientes[i].getPrueba()[0].getAltura(), masaMuscular, clientes[i].getPrueba()[0].isEnfermedadC(), 
					clientes[i].getPrueba()[0].isHipertension());
		else
			throw new ENoEncontrado();
	}
	
	public int[] cantClientes(String nombres, String apellidos) {
		int[] rangos = new int[5];
		for (int i = 0; i < clientes.length; i++) {
				if(clientes[i].getEjercicio(nombres) == true) {
					if (clientes[i].getEdad() < 18)
						rangos[0] = clientes[i].getEdad();
					else if (clientes[i].getEdad() >= 18 && clientes[i].getEdad() <= 29)
						rangos[1] = clientes[i].getEdad();
					else if (clientes[i].getEdad() >= 30 && clientes[i].getEdad() <= 45)
						rangos[2] = clientes[i].getEdad();
					else if (clientes[i].getEdad() >= 46 && clientes[i].getEdad() <= 59)
						rangos[3] = clientes[i].getEdad();
					else
						rangos[4] = clientes[i].getEdad();
				}
		}
		return rangos;
	}
	
	public String[] buscarEjercicioCliente(String nombre) throws ENoExiste, ENinguno {
		String[] retorno = new String[0];
		int j = 0;
		for (int i = 0; i < ejercicios.length; i++) {
			if (ejercicios[i].getNombre().equals(nombre))
				j = 1;
		}
		if (j == 0) throw new ENoExiste("El ejercicio no existe");
		for (int i = 0; i < clientes.length; i++) {
			if (clientes[i].getEjercicio(nombre) == true) {
				retorno = Arrays.copyOf(retorno, retorno.length + 1);
				retorno[retorno.length - 1] = clientes[i].getNombres();
			}
		}
		if (retorno.length == 0) throw new ENinguno("Ningun cliente tiene el ejercicio");
		return retorno;
	}
	
	public Pruebas retorno(String nombre, int mes) {
		int i = buscarCliente(nombre);
		if (i != -1 && mes < clientes[i].getPrueba().length)
			return clientes[i].getPrueba()[mes];
		else
			return null;
	}
	
}
