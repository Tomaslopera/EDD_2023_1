package Principal;

public class Reserva {

	private String idReserva;
	private Vuelos vuelo;
	private Cliente cliente;
	private boolean claseEje;
	private double precio;
	
	public static int reserva = 0;
	
	public Reserva(Vuelos vuelo, Cliente cliente, boolean claseEje, double precio) {
		super();
		this.idReserva = "reserva_" + ++reserva;
		this.vuelo = vuelo;
		this.cliente = cliente;
		this.claseEje = claseEje;
		this.precio = precio;
		aumentarMillar();
	}
	
	private void aumentarMillar() {
		int millasIniciales = vuelo.getMillas();
		int millasExtras = 0;
		
		if (cliente.isVIP()) {
			millasExtras += millasIniciales*0.1;
		}
		
		if (claseEje) {
			millasExtras += millasIniciales*0.05;			
		}
		
		cliente.setMillas(millasExtras+millasIniciales);
	}

	public String getIdReserva() {
		return idReserva;
	}

	public void setIdReserva(String idReserva) {
		this.idReserva = idReserva;
	}

	public Vuelos getVuelo() {
		return vuelo;
	}

	public void setVuelo(Vuelos vuelo) {
		this.vuelo = vuelo;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public boolean isClaseEje() {
		return claseEje;
	}

	public void setClaseEje(boolean claseEje) {
		this.claseEje = claseEje;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	
	
}
