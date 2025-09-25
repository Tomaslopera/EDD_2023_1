package Principal;

import java.sql.Date;

public class Rutinas {
	
	private Ejercicios ejercicios;
	private Entrenadores entrenador;
	private Date fechaInicio, fechaFin;
	
	public Rutinas(Ejercicios ejercicios, Entrenadores entrenador, Date fechaInicio, Date fechaFin) {
		super();
		this.ejercicios = ejercicios;
		this.entrenador = entrenador;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}

	public Ejercicios getEjercicios() {
		return ejercicios;
	}

	public void setEjercicios(Ejercicios ejercicios) {
		this.ejercicios = ejercicios;
	}

	public Entrenadores getEntrenador() {
		return entrenador;
	}

	public void setEntrenador(Entrenadores entrenador) {
		this.entrenador = entrenador;
	}

	public Date getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public Date getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}
	
	

}
