package Principal;

public class Principal {
	
	public static void main(String[] args) {
	
		Rectangulo r1 = new Rectangulo(4, 10);
		
		double p = r1.perimetro();
		double a = r1.area();
		
		System.out.println("Perimetro: " + p);
		System.out.println("Área: " + a);
		
	}
	
}
