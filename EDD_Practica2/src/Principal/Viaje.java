package Principal;

import java.util.Arrays;
import java.util.Date;

	enum Status{PROCESO, VIAJE, ENTREGADO};

public class Viaje {
	
	private String id;
	private Date fecha, hora;
	private Chofer chofer;
	private Camion camion;
	private Ciudad[] ciudades;
	private Pedido[] pedidos;
	private Status status;
	private static int viajes = 0;
	
	public Viaje(Date fecha, Date hora, Chofer chofer, Camion camion, Ciudad[] ciudades) {
		super();
		this.id = "viaje_" + ++viajes;
		this.fecha = fecha;
		this.hora = hora;
		this.chofer = chofer;
		this.camion = camion;
		this.ciudades = new Ciudad[4];;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Date getHora() {
		return hora;
	}

	public void setHora(Date hora) {
		this.hora = hora;
	}

	public Chofer getChofer() {
		return chofer;
	}

	public void setChofer(Chofer chofer) {
		this.chofer = chofer;
	}

	public Camion getCamion() {
		return camion;
	}

	public void setCamion(Camion camion) {
		this.camion = camion;
	}

	public Ciudad[] getCiudades() {
		return ciudades;
	}

	public void setCiudades(Ciudad[] ciudades) {
		this.ciudades = ciudades;
	}

	public Pedido[] getPedidos() {
		return pedidos;
	}

	public void setPedidos(Pedido[] pedidos) {
		this.pedidos = pedidos;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}
	
	public void addPedido(String tipoCarga, Ciudad origen, Ciudad destino, Date fechaSolicitud, Date fechaViaje) {
		pedidos = Arrays.copyOf(pedidos, pedidos.length + 1);
		pedidos[pedidos.length - 1] = new Pedido(tipoCarga, origen, destino, fechaSolicitud, fechaViaje);
	}

}
