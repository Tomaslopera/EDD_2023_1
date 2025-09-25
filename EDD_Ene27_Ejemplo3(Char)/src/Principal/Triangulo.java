package Principal;

public class Triangulo {
	
	private double l1;
	private double l2;
	private double l3;
	
	public Triangulo(double l1, double l2, double l3) {
		super();
		this.l1 = l1;
		this.l2 = l2;
		this.l3 = l3;
	}
	
	public char clasificacion() {
		if (l1 == l2 && l1 == l3) {
			return 'q';
		} else if (l1 == l2 || l1 == l3 || l2 == l3) {
			return 'i';
		} else {
			return 'e';
		}
	}
	
//	METODO DE (OPERADOR ? U OPERADOR TERNARIO)
	public char clasificacion1() {
		return (l1 == l2 && l1 == l3)? 'q': (l1 == l2 || l1 == l3 || l2 == l3)? 'i': 'e';
	}
	
	public double perimetro() {
		double perimetro = l1+l2+l3;
		return perimetro;
	}
	
	public double area() {
		double area;
		double s = (l1 + l2 + l3)/2;
		double ope = Math.abs(s * (s - l1) * (s - l2) * (s - l3));
		area = Math.sqrt(ope);
		return area;
		
	}

	
	
}
