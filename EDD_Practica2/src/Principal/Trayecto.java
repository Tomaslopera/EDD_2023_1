package Principal;

public class Trayecto {

	private Ciudad ciudad1;
	private Ciudad ciudad2;
	private double distancia;
	
	public Trayecto(Ciudad ciudad1, Ciudad ciudad2, double distancia) {
		super();
		this.ciudad1 = ciudad1;
		this.ciudad2 = ciudad2;
		this.distancia = distancia;
	}
	
	public Ciudad getCiudad1() {
		return ciudad1;
	}
	
	public void setCiudad1(Ciudad ciudad1) {
		this.ciudad1 = ciudad1;
	}
	
	public Ciudad getCiudad2() {
		return ciudad2;
	}
	
	public void setCiudad2(Ciudad ciudad2) {
		this.ciudad2 = ciudad2;
	}
	
	public double getDistancia() {
		return distancia;
	}
	
	public void setDistancia(double distancia) {
		this.distancia = distancia;
	}
	
	
}
