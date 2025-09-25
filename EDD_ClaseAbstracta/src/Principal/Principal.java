package Principal;

public class Principal {

	public static void main(String[] args) {
		
		Estudiante estudiante = new Estudiante("Tomas", 2, "Universidad EIA");
		Empleado empleado = new Empleado("Carlos", 1899000, "Maquinantio");
		
		System.out.println(estudiante.DameDescripcion());
		System.out.println(empleado.DameDescripcion()); 
//		Ambos métodos cumplen con la misma función pero al ser diferentes las necesidades se sobreescriben

	}

}
