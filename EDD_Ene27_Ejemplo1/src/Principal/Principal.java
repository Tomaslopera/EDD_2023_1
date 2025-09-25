package Principal;

public class Principal {

	public static void main(String[] args) {
		
		Cuerpo cuerpo = new Cuerpo();
		
		cuerpo.setEspacio(100);
		cuerpo.setTiempo(15);

		double v = cuerpo.calcularVelocidad();
		
		System.out.println("Velocidad: " + v);
		
	}

}
