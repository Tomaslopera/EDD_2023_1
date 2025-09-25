package Principal;

import java.util.Date;

	enum Ciudad{BOGOTA, CALI, MEDELLIN, MANIZALES};

public class Pedido {
	
	private String tipoCarga;
	private String id;
	private double cantKms;
	private Ciudad origen;
	private Ciudad destino;
	private Date fechaSolicitud;
	private Date fechaViaje;
	public static int pedidos = 0;
	
	public Pedido(String tipoCarga, Ciudad origen, Ciudad destino, Date fechaSolicitud, Date fechaViaje) {
		super();
		this.id = "pedido_" + ++pedidos;
		this.tipoCarga = tipoCarga;
		this.origen = origen;
		this.destino = destino;
		this.fechaSolicitud = fechaSolicitud;
		this.fechaViaje = fechaViaje;
	}
	
	public String getTipoCarga() {
		return tipoCarga;
	}
	
	public void setTipoCarga(String tipoCarga) {
		this.tipoCarga = tipoCarga;
	}
	
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public double getCantKms() {
		return cantKms;
	}
	
	public void setCantKms(double cantKms) {
		this.cantKms = cantKms;
	}
	
	public Ciudad getOrigen() {
		return origen;
	}
	
	public void setOrigen(Ciudad origen) {
		this.origen = origen;
	}
	
	public Ciudad getDestino() {
		return destino;
	}
	
	public void setDestino(Ciudad destino) {
		this.destino = destino;
	}
	
	public Date getFechaSolicitud() {
		return fechaSolicitud;
	}
	
	public void setFechaSolicitud(Date fechaSolicitud) {
		this.fechaSolicitud = fechaSolicitud;
	}
	
	public Date getFechaViaje() {
		return fechaViaje;
	}
	
	public void setFechaViaje(Date fechaViaje) {
		this.fechaViaje = fechaViaje;
	}
	
	
	
}
