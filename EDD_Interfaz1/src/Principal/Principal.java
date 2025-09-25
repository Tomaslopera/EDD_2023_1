package Principal;
import java.util.Arrays;

public class Principal {

	public static void main(String[] args) {
		
		Empleado[] arregloem = new Empleado[6];
		
		arregloem[0] = new Empleado("Carlos", 1899000, "Maquinantio");
		arregloem[1] = new Empleado("Gonza", 2499000, "Maquinantio");
		arregloem[2] = new Empleado("Laura", 1199000, "Maquinantio");
		arregloem[3] = new Empleado("Evelyn", 1099000, "Maquinantio");
		arregloem[4] = new Empleado("Luis", 1239000, "Maquinantio");
		arregloem[5] = new Empleado("Mauro", 1499000, "Maquinantio");
		
			Arrays.sort(arregloem); //Extensión que permite ordenar arreglos (Interfaz utilizada en la clase Empleado)
		
		for (int i = 0; i < arregloem.length; i++) {
			System.out.println(arregloem[i].DameDescripcion());
			System.out.println("");
		}
		
	}	

}
