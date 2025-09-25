package Principal;

public class MembresiaPlus extends Membresia{

	private int cantServicios;
	
	public MembresiaPlus(String nombre, double precio, int cantReservas, int cantServicios) {
		super(nombre, precio, cantReservas);
		this.cantServicios = cantServicios;
	}

	public int getCantServicios() {
		return cantServicios;
	}

	public void setCantServicios(int cantServicios) {
		this.cantServicios = cantServicios;
	}	
	
	
	
}
