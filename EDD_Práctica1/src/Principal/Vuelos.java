package Principal;
import java.util.Date;

public class Vuelos {

	private String idVuelo;
	private Date fechaSalida, fechaLLegada;
	private Avion avion;
	private Aeropuerto origen, destino;
	private int millas;
	private double precio;
	
	public static int vuelo = 0;
	
	public Vuelos(Date fechaSalida, Date fechaLLegada, Avion avion, Aeropuerto origen,
			Aeropuerto destino, int millas, double precio) {
		super();
		this.idVuelo = "vuelo_" + ++vuelo;
		this.fechaSalida = fechaSalida;
		this.fechaLLegada = fechaLLegada;
		this.avion = avion;
		this.origen = origen;
		this.destino = destino;
		this.millas = millas;
		this.precio = precio;
	}

	public String getIdVuelo() {
		return idVuelo;
	}

	public void setIdVuelo(String idVuelo) {
		this.idVuelo = idVuelo;
	}

	public Date getFechaSalida() {
		return fechaSalida;
	}

	public void setFechaSalida(Date fechaSalida) {
		this.fechaSalida = fechaSalida;
	}

	public Date getFechaLLegada() {
		return fechaLLegada;
	}

	public void setFechaLLegada(Date fechaLLegada) {
		this.fechaLLegada = fechaLLegada;
	}

	public Avion getAvion() {
		return avion;
	}

	public void setAvion(Avion avion) {
		this.avion = avion;
	}

	public Aeropuerto getOrigen() {
		return origen;
	}

	public void setOrigen(Aeropuerto origen) {
		this.origen = origen;
	}

	public Aeropuerto getDestino() {
		return destino;
	}

	public void setDestino(Aeropuerto destino) {
		this.destino = destino;
	}

	public int getMillas() {
		return millas;
	}

	public void setMillas(int millas) {
		this.millas = millas;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	
	
}
