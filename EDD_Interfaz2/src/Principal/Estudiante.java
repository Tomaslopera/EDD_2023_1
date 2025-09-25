package Principal;
import java.util.Scanner;

public class Estudiante extends Persona implements Interfaz1, Interfaz2{
	
	private int grado;
	private String institucion;

	public Estudiante(String nombre, int grado, String institucion) {
		super(nombre);
		this.grado = grado;
		this.institucion = institucion;
	}

	@Override //Es un método obligatorio para la clase que genera la interfaz, pero es único para esa clase por más que herede
	public String DameDescripcion() {
		return "Nombre: " + super.getNombre() + "\n"
				+ "Institución: " + institucion + "\n"
				+ "Grado: " + grado;
	}

	@Override
	public int Bachillerato() {
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		while (flag) {
			if (grado > 5) {
				this.grado = grado;
				flag = false;
			} else {
				System.out.println("El grado ingresado no corresponder a Bachillerato. "
						+ "Ingrese un grado de Bachillerato: ");
				grado = sc.nextInt();
			}	
		}
		return 0;
	}

	

}
