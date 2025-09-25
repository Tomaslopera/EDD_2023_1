package Principal;

public class Principal {

	public static void main(String[] args) {
		
		Estudiante estudiante = new Estudiante("Tomas", 2, "José María Berrio");
		
		estudiante.Bachillerato();
		System.out.println(estudiante.DameDescripcion()); 
//		Ambos métodos cumplen con la misma función pero al ser diferentes las necesidades se sobreescriben

	}

}
