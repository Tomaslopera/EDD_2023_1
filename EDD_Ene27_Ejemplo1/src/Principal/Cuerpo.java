package Principal;

public class Cuerpo {
	
	private double tiempo;
	private double espacio;
	
//	Obtener el valor
	public double getTiempo() {
		return tiempo;
	}

//	Modificar el valor
	public void setTiempo(double tiempo) {
		this.tiempo = tiempo;
	}

	public double getEspacio() {
		return espacio;
	}

	public void setEspacio(double Espacio) {
		this.espacio = Espacio;
	}
	
	public double calcularVelocidad() {
		double velocidad;
		velocidad = this.espacio/this.tiempo;
		return velocidad;
	}

}
