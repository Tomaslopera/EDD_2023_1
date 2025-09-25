package Principal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Date;

public class Rutina implements Serializable{
	
	private String nombre;
	private Entrenador entrenador;
	private LocalDate[] fecha;
	private int cupo;
	private boolean activo;
	
	public Rutina(String nombre, Entrenador entrenador, LocalDate[] fecha, int cupo) {
		super();
		this.nombre = nombre;
		this.entrenador = entrenador;
		this.fecha = fecha; /* new Date[0] */
		this.cupo = cupo;
		setActivo(true);
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public Entrenador getEntrenador() {
		return entrenador;
	}
	
	public void setEntrenador(Entrenador entrenador) {
		this.entrenador = entrenador;
	}
	
	public LocalDate[] getFecha() {
		return fecha;
	}
	
	public void setFecha(LocalDate[] fecha2) {
		this.fecha = fecha2;
	}

	public int getCupo() {
		return cupo;
	}

	public void setCupo(int cupo) {
		this.cupo = cupo;
	}
	
	public void escribirRutina(String address) throws IOException{
	     FileOutputStream f = new FileOutputStream(address);
	     ObjectOutputStream o = new ObjectOutputStream(f);
	     o.writeObject(this);
	     o.close();
	     f.close();
	     
	     
	}
	
	public void leerRutina(File f) throws IOException, ClassNotFoundException{
		FileInputStream in = new FileInputStream(f);
		ObjectInputStream o = new ObjectInputStream(in);
		Rutina rut = (Rutina)o.readObject();
		
		this.nombre = rut.getNombre();
		this.entrenador = rut.getEntrenador();
		this.fecha = rut.getFecha();
		this.cupo = rut.getCupo();
		
		o.close();
		in.close();
	}
	
	public DayOfWeek retornoDia(LocalDate[] fecha) {
		return fecha[0].getDayOfWeek();
	}

	public boolean isActivo() {
		return activo;
	}

	public void setActivo(boolean activo) {
		this.activo = activo;
	}

}
