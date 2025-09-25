import java.util.*;

public class Produccion {
	
	enum Dias{
		LUNES("LUN"), MARTES("MAR"), MIERCOLES("MIE"), JUEVES("JUE"), VIERNES("VIE");
		
		private String abreviatura;

		private Dias(String abreviatura) {
			this.abreviatura = abreviatura;
		}
		
		public String getAbreviatura() {
			return abreviatura;
		}
	}
	
	enum Productos{
		P1, P2, P3, P4, P5, P6, P7, P8, P9, P10;
	}
	
	int a = Dias.values().length;
	int b = Productos.values().length;
	
	private int[][] produccion = new int[a][b];
	
	public int[][] getProduccion() {
		return produccion;
	}

	public void setProduccion(int[][] produccion) {
		this.produccion = produccion;
	}
	
	public int produccionTotal(){
		int suma = 0;
		for (int i = 0; i < 5; i++) {
			for (int j = 0; j < 10; j++) {
				suma += produccion[i][j];
			}
		}
		return suma;
	}
	
	public int produccionDiaria(int dia) {
		int suma = 0;
		for (int i = 0; i < 10; i++) {
			suma += produccion[dia][i];
		}
		return suma;
	}
	
	public int produccionProducto(int p) {
		int suma = 0;
		for (int i = 0; i < 5; i++) {
			suma += produccion[i][p];
		}
		return suma;
	}
	
	
//	
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Produccion p = new Produccion();
		
		for (int i = 0; i < 5; i++) {
			System.out.println("\n");
			System.out.print("Día " + (i + 1) + "\t");
			for (int j = 0; j < 10; j++) {
				p.getProduccion()[i][j] = (int)(Math.random()*50+1);
				System.out.print(p.getProduccion()[i][j] + "\t");
			}
		}
		
		System.out.println("\n");
		System.out.println("Seleccione un día (lunes, martes, miercoles, jueves, viernes): ");
		String x = sc.next().toUpperCase();
		
		Dias dia = Enum.valueOf(Dias.class, x);
		
		System.out.println("Produccion " + dia.getAbreviatura() + ": " + p.produccionDiaria(dia.ordinal()));
		
		System.out.println("Seleccione un producto(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10): ");
		String y = sc.next().toUpperCase();
		
		Productos p1 = Enum.valueOf(Productos.class, y);
		
		System.out.println("Produccion " + p1 + ": " + p.produccionProducto(p1.ordinal())); 
		//Método para saber en que posición está el enum: .ordinal()
		
		System.out.println("Producción total: " + p.produccionTotal());
		
		
	}
	
}



