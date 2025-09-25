import java.util.*;

public class Principal {
	
//	enum Talla {PEQUEÑO, MEDIANO, GRANDE, MUY_GRANDE};
	
	enum Talla{
		
		PEQUEÑO("S"), MEDIANO("M"), GRANDE("L"), MUY_GRANDE("XL");
		
		private String abreviatura;

		private Talla(String abreviatura) {
			this.abreviatura = abreviatura;
		}
		
		public String getAbreviatura() {
			return abreviatura;
		}
		
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Introduce una talla: PEQUEÑO, MEDIANO, GRANDE, MUY_GRANDE");
		String x = sc.next().toUpperCase();
		
		Talla y = Enum.valueOf(Talla.class, x);
		
		System.out.println("Talla: " + y);
		System.out.println("Abreviatura: " + y.getAbreviatura());
		
//		Talla s = Talla.PEQUEÑO;
//		Talla m = Talla.MEDIANO;
//		Talla l = Talla.GRANDE;
//		Talla xl = Talla.MUY_GRANDE; 
		
	}

}
