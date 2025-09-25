package Principal;

public class Rectangulo {
	
	private double alto;
	private double ancho;
	
	public Rectangulo(double alto, double ancho) {
		super();
		this.alto = alto;
		this.ancho = ancho;
	}

	public double perimetro() {
		double perimetro;
		perimetro = alto*2 + ancho*2;
		return perimetro;
	}
	
	public double area() {
		double area;
		area = alto*ancho;
		return area;
	}
	
	
}
