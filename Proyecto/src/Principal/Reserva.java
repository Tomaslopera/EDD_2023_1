package Principal;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;

public class Reserva implements Serializable{
	
	private Rutina rutina;
	private Cliente cliente;
	private LocalDate fechaReserva;
	
	public Reserva(Rutina rutina, Cliente cliente, LocalDate fechaReserva) {
		super();
		this.rutina = rutina;
		this.cliente = cliente;
		this.fechaReserva = fechaReserva;
	}

	public Rutina getRutina() {
		return rutina;
	}
	
	public void setRutina(Rutina rutina) {
		this.rutina = rutina;
	}
	
	public Cliente getCliente() {
		return cliente;
	}
	
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	
	public LocalDate getFechaReserva() {
		return fechaReserva;
	}
	
	public void setFechaReserva(LocalDate fechaReserva) {
		this.fechaReserva = fechaReserva;
	}
	
	public void escribirReserva(String address) throws IOException{
	     FileOutputStream f = new FileOutputStream(address);
	     ObjectOutputStream o = new ObjectOutputStream(f);
	     o.writeObject(this);
	     o.close();
	     f.close();
	     
	     
	}
	
	public void leerReserva(File f) throws IOException, ClassNotFoundException{
		FileInputStream in = new FileInputStream(f);
		ObjectInputStream o = new ObjectInputStream(in);
		Reserva res = (Reserva)o.readObject();
		
		this.rutina =res.getRutina();
		this.cliente = res.getCliente();
		this.fechaReserva = res.getFechaReserva();
		
		o.close();
		in.close();
	}
	
}
