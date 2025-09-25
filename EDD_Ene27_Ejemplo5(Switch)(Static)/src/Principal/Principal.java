package Principal;

public class Principal {

	public static void main(String[] args) {
		
		Estudiante est1 = new Estudiante(4, 4, 4);
		Estudiante est2 = new Estudiante(2, 5, 4);
		Estudiante est3 = new Estudiante(3, 4, 5);
		Estudiante est4 = new Estudiante(2, 5, 5);
		Estudiante est5 = new Estudiante(4, 5, 3);
		Estudiante est6 = new Estudiante(2, 3, 4);
		
		est1.resultado();
		est2.resultado();
		est3.resultado();
		est4.resultado();
		est5.resultado();
		est6.resultado();
		
		System.out.println("Cantidad Estudiantes: " + Estudiante.getCantE());
		
	}

}
