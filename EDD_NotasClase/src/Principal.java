import java.util.Random;

public class Principal {

	public static void main(String[] args) {
		
		double a = Double.POSITIVE_INFINITY; //Inicializar en infinito
		
//		OPERADOR TERNARIO ?
		
//			resultado = (condicion)?valor1:valor2;
		
		int x = 10, y = 2, mayor = 0;
		
		mayor=(x>y)?x:y;
		
//			LOS : FUNCIONAN COMO UN ELSE O UN ELSE IF
		
		if (x>y)
			   mayor = x;
			else
			   mayor = y;
		
//		JAVA.UTIL.RANDOM
		
		Random numAleatorio = new Random();
		// Constructor pasadole una semilla
		Random numAleatorio1 = new Random(234);

		// Numero entero entre 25 y 75
		int n = numAleatorio.nextInt(75-25+1) + 25;

		// Asigna una nueva semilla
		numAleatorio.setSeed(1235);

		// Numero decimal entre 0.0 y 1.0
		double d = numAleatorio.nextDouble();
		
		
		// Genera un boolean de forma aleatoria
		boolean moneda = numAleatorio.nextBoolean();

		// Si es verdadero cara y sino cruz
		if (moneda) {
			System.out.println("Cara");
		} else {
			System.out.println("Cruz");
		}
		
		
//		SWITCH
		
		int month = 2;
		int year = 2021;
		int numDays = 0;

		switch (month) {
		    case 1: case 3: case 5:   // January March May
		    case 7: case 8: case 10:  // July August October
		    case 12:
		        numDays = 31;
		        break;
		    case 4: case 6:   // April June
		    case 9: case 11:  // September November
		        numDays = 30;
		        break;
		    case 2: // February
		        if (((year % 4 == 0) && 
		             !(year % 100 == 0))
		             || (year % 400 == 0))
		            numDays = 29;
		        else
		            numDays = 28;
		        break;
		    default:
		        System.out.println("Invalid month.");
		        break;
		}
		
	}
	
}
