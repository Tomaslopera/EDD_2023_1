package Principal;

public class Principal {

	public static void main(String[] args) {
		
		Triangulo t1 = new Triangulo(10, 8, 5);
		
		System.out.println("Perimetro: " + t1.perimetro() + "\n"
				+ "Area: " + t1.area());

	}

}
