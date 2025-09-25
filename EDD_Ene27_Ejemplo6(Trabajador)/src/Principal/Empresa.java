package Principal;
import java.util.*;

public class Empresa {
	
	private Trabajador[] trabajador = new Trabajador[0];

	public void agregarTrabajador(String nombre, double salario) {	
		trabajador = Arrays.copyOf(trabajador, trabajador.length+1);
		trabajador[trabajador.length - 1] = new Trabajador(nombre, salario);
	}
	
	public Trabajador[] eliminarTrabajador(int posicion) {
//		Trabajador[] nuevoArray = new Trabajador[trabajador.length - 1];
		System.arraycopy(trabajador, posicion + 1, trabajador, posicion, trabajador.length - posicion - 1);
//		if (posicion >= 0){
//	           System.arraycopy(trabajador, 0, nuevoArray, 0, posicion);
//	     }
//	    if (nuevoArray.length > posicion){
//	    	 System.arraycopy(trabajador, posicion + 1, nuevoArray, posicion, nuevoArray.length - posicion);
//	     }
		Arrays.copyOf(trabajador, trabajador.length - 1);
	    return trabajador;
	}
	
	public int buscarTrabajador(String nombre) { // ???
		int i = 0;
		while (++i<trabajador.length && trabajador[i].getNombre().compareTo(nombre) != 0);
		return (--i < trabajador.length)? i:-1;
	}
	
	public void asignarDias(String nombre, int cantidad) {	
		int index = buscarTrabajador(nombre);
		if (index != -1) {
			trabajador[index].setDiasT(cantidad);
		}
	}
	
	public double menorSalario() {
		double menorS = Double.POSITIVE_INFINITY; //Inicializar en infinito
		for (int i = 0; i < trabajador.length; i++) {
			if (trabajador[i].calcularSalario() < menorS) {
				menorS = trabajador[i].calcularSalario();
			}
		}
		return menorS;
	}
	
	public int posicionSalario() {
		double menorS = Double.POSITIVE_INFINITY;
		int pos = -1;
		for (int i = 0; i < trabajador.length; i++) {
			double salario = trabajador[i].calcularSalario();
			if (menorS > salario && salario > 0) {
				menorS = salario;
				pos = i;
			}
		}
		return pos;
	}
	
//	
	
	private Proyecto[] proyectos = new Proyecto[20];
	
	public void agregarProyectos(String nombre) {
		for (int i = 0; i < proyectos.length; i++) {
			proyectos[i] = new Proyecto(nombre);
		}
	}
	
	public void agregarHoras(int i, int mes, int hora) {
		proyectos[i].setHorasMes(hora, mes);
	}
	
	public void generarDatos() {
		for (int i = 0; i < proyectos.length; i++) {
			for (int j = 0; j < 12; j++) {
				proyectos[i].setHorasMes((int)(Math.random()*(200-150+1)+150), j);
//				System.out.println("[" + (i+1) + "][" + (j+1) + "] = " + proyectos[i].getHorasMes(j));
			}	
		}
	}
	
	public int horasTotalesMes(int j) {
		int total = 0;
		for (int i = 0; i < proyectos.length; i++) {
			total += proyectos[i].getHorasMes(j);
		}
		return total;
	}
	
	public int horasTotalesProyecto(int i){
		int total = 0;
		for (int j = 0; j < 12; j++) {
			total += proyectos[i].getHorasMes(j);
		}
		return total;
	}
	
	public int horasTotales() {
		int total = 0;
		for (int i = 0; i < proyectos.length; i++) {
			total += proyectos[i].totalHoras();
		}
		return total;
	}
	
	
	
	
	

}
