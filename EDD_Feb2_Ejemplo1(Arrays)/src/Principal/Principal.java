package Principal;
import java.util.Arrays;

public class Principal {

	public static void main(String[] args) {
		
//		Método arraycopy
		
		int[] c = {1, 2, 3, 4};
		int[] d = {0, 0, 0, 0, 0, 0};
		
		System.arraycopy(c, 0, d, 1, c.length);
		
//		c = Source array
//		0 = Starting position in source array
//		d = Destination array
//		0 = Starting position in destination array
//		c.lenght = number of elements to be copied
		
		for (int i = 0; i < d.length; i++) {
			System.out.println(d[i]);
		}
		
//		Método copyOf
		
		int[] y = new int[1];
		y[0] = 4;
		
		y= Arrays.copyOf(y, y.length+1); //INCREMENTAR EL ARREGLO
		
		y[y.length-1]=5; // Adicionar el 5 al final de arreglo
		
//		Método Fill
		
		int[] z = new int[10];
		
		Arrays.fill(z,5); // Llena el arreglo con 5 en las 10 posiciones
		
		Arrays.fill(z,3,6,8); // //Llena el arreglo desde la posición con índice 3 hasta la posición 5 con el valor 8
		
//		Método equals
		
		int[] x = {1, 3, 2};
		int[] w = {1, 2, 3};
		
		Arrays.equals(x, z); // Igualdad en elementos en la misma posición
		
//		Método sort
		
		Arrays.sort(x); // Ordena un arreglo en forma ascendente
		
//		Suma de arrays
		
		int arr[] = new int[] {12,34,45,21,33,4};
	    int sum = Arrays.stream(arr).parallel().reduce(0,(a,b)->  a + b); // Se puede usar solo con el reduce, excluyendo el parallel
	    int sum1 = Arrays.stream(arr).sum();
	    System.out.println("Array Sum: " + sum);
	    System.out.println("Array Sum: " + sum1);
	    
//	    For each

	    int[] values = {2, 6, 7, 12, 5};
	     
	    double total = 0;
	    for (int val : values) {
	        total += val;
	      }
	      
	      System.out.println(total);
	    
	}

}
