package Principal;

import java.util.Arrays;

public class Recursividad {

	//Solucion Iterativa (Factorial)
	
	public static long factorial(long n) {
		long f = 1;
		for(int i = 1;  i <= n; i++)
			f *= i;
		return f;
	}
	
	//Solucion Recursiva (Factorial)
	
	public static long factorial1(long n) {
		if (n == 1 || n == 0)
			return 1;
		else
			return n * factorial1(n - 1); // Llamada recursiva
	}
	
	// Suma de numeros hasta N
	
	public static long suma(long n) {
		if (n == 1)
			return 1;
		else
			return n + suma(n - 1); // Llamada recursiva
	}
	
	// Suma de arreglos
	
	public static long sumaArrays(long[] n, int bus) {
		if (n.length - 1 == bus)
			return n[n.length - 1];
		else
			return n[bus] + sumaArrays(n, bus + 1); // Llamada recursiva
		
	}
	
	// Numero Maximo de un arreglo
	
	public static long numeroMax(long[] lista, int indice, long elementoMaximo) {
	    if (indice == lista.length) 
	        return elementoMaximo;
	    else {
	    	if (lista[indice] >= elementoMaximo)
	    		elementoMaximo = lista[indice];
	        return numeroMax(lista, indice + 1, elementoMaximo); // Llamada recursiva
	    }
	}
	
	// Numero Maximo Profe
	
	public static int maxList(int[] lista) {
		if (lista != null) 
			return maxList(lista, 0);
		else 
			return -1;
	}
	
	public static int maxList(int[] lista, int i) {
		if (i == lista.length)
			return lista[lista.length - 1];
		return Math.max(lista[i], maxList(lista, i));
	}
	
	// Invertir una cadena
	
	public static String invertirArreglo(String s) { // Método para saber cual es el indice y no presente error
		return invertirArreglo(s, s.length() - 1);
	}
	
	public static String invertirArreglo(String s, int indice) {
		if (indice == 0)
			return String.valueOf(s.charAt(indice)); // Concatenar un String, charAt -> Tomar la posicion de un arreglp
		else 
			return String.valueOf(s.charAt(indice)) + invertirArreglo(s, indice - 1); 
		
	}
	
	// Palabra palindrome
	
	public static boolean palindrome(String s) {
		return palindrome(s, s.length() - 1, 0);
	}
	
	public static boolean palindrome(String s, int i, int j) {
		if (j >= i) 
			return true;
		else
			return (String.valueOf(s.charAt(i)).equals(String.valueOf(s.charAt(j))))? palindrome(s, i -1, j + 1): false;
	}
	
	// Divide y venceras
	
	public static int dividirVencer(int[] s) {
		return dividirVencer(s, s.length - 1, 0);
	}
	
	public static int dividirVencer(int[] s, int i, int j) {
		if (j == i)
			return s[i];
		int medio = (i + j)/2;
		return dividirVencer(s, medio, i) + dividirVencer(s, j, medio + 1);	
	}
	
	// Número máximo de un arreglo
	
	public static int numMaxD(int[] s) {
		return numMaxD(s, 0, s.length - 1);
	}
	
	public static int numMaxD(int[] s, int i, int j) {
		int aux1, aux2;
		if (i >= j) 
			return s[i];
		else {
			int mitad = (i + j) / 2;
	        aux1 = numMaxD(s, i, mitad);
	        aux2 = numMaxD(s, mitad + 1, j);
	        return Math.max(aux1, aux2); // return (a >= b)? a: b;
		}
	}
	
	// Hanoi
	
	public static void hanoi(int discos) {
		hanoi(discos, 1, 2, 3);
	}
	
	public static void hanoi(int discos, int origen, int intermedio, int destino) {
	    if (discos == 1) {
	        System.out.println("Mover disco 1 de " + origen + " a " + destino);
	    } else {
	        hanoi(discos-1, origen, destino, intermedio);
	        System.out.println("Mover disco " + discos + " de " + origen + " a " + destino);
	        hanoi(discos-1, intermedio, origen, destino);
	    }
	}
	
	// Suma elementos de matriz
	
	public static void sumM(int[][] n) {
		sumM(n, 0, 0);
	}
	
	public static int sumM(int[][] n, int i, int j) {
		if (i == n.length)
			return 0;
		if (j == n[i].length)
			return sumM(n, i + 1, 0);
		return n[i][j] + sumM(n, i, j + 1);
	}
	
	// Suma de pares en un arreglo
	
	public static int sumaPares(int[] n) {
		return sumaPares(n, 0);
	}
	
	public static int sumaPares(int[] n, int i /* int  */) {
		if (i == n.length) 
			return 0;
		return (n[i] % 2 == 0)? 1 + sumaPares(n, i + 1) : sumaPares(n, i + 1);
	}
	
	// Fibbonacci
	
	public static int fibonacciRecursivo(int n) {
		 
        //CASO BASE, si es cero devuelve un cero
        //Puedes poner n&lt;=0 tamvien para incluir negativos
        if (n == 0) {
            return 0;
        //CASO BASE, si es 1 devuelve un 1    
        } else if (n == 1) {
            return 1;
        } else {
            //Hago la suma
            return fibonacciRecursivo(n - 1) + fibonacciRecursivo(n - 2);
        }
 
	}

	// Invertir un numero
	
	public static int invertirNum(int num, int pos){
        
        //Si es menor que 10 devuelvo el numero (el ultimo numero)
        if(num < 10){
            return num; 
        }else{
            //Cojo el modulo del numero y lo multiplico por la potencia (4 * 100) por ejemplo
            return (num % 10) * (int) Math.pow(10, pos) + (invertirNum(num/10, pos-1));
        }
         
    }
	
	// Potencia de un numero
	
	public static double potencia(int base, int exponente) {
		 
        if (exponente == 0) { //caso base
            return 1; //10^0 = 1
        } else if (exponente == 1) { //caso base
            return base; //10^1 = 10
        } else if (exponente < 0) { //Exponente negativo
            return potencia(base, exponente + 1) / base;
        } else {  //Exponente positivo
            return base * potencia(base, exponente - 1);
        }
 
    }
	
	// Tarea
	
	public static int[] pares(int[] numeros) {
		int[] pares = new int[0];
		return pares(numeros, 0, pares);
	}
	
	private static int[] pares(int[] numeros, int i, int[] pares) {
		if(i==numeros.length) {
			return pares;
		}
		if(numeros[i]%2 == 0) {
			pares = Arrays.copyOf(pares, pares.length+1);
			pares[pares.length-1] = numeros[i];
		}
		return pares(numeros, i+1, pares);
	}
	
	public static String[] hanoiR (int discoMayor, char origen, char medio, char destino) {
		String[] retorno = new String[0];
		return hanoiR (discoMayor, origen, medio, destino, retorno);
	}
	
	public static String[] hanoiR (int discoMayor, char origen, char medio, char destino, String[] retorno) {
		if (discoMayor == 1) {
			retorno = Arrays.copyOf(retorno, retorno.length+1);
			retorno[retorno.length-1] = "Disco 1 de "+ origen + " a " +  destino;
		} else {
			retorno = hanoiR(discoMayor-1, origen, destino, medio, retorno);
			retorno = Arrays.copyOf(retorno, retorno.length+1);
			retorno[retorno.length-1] = "Disco " + discoMayor + " de " + origen + " a " + destino;
			retorno = hanoiR(discoMayor-1, medio, origen, destino, retorno);
		}
		return retorno;
	}
	
	// Main
	
	public static void main(String[] args) {
		
		System.out.println("Suma: " + suma(7));
		long[] arreglo = {1, 2, 10, 4, 5, 20};
		
		System.out.println("Arreglo: " + sumaArrays(arreglo, 0));
		
		System.out.println("Numero máximo: " + numeroMax(arreglo, 0, 0));
		
		int[] arreglo1 = {4, 5, 20, 10, 2, 3};
		System.out.println("SumaMax: " + subsecuenciaSumaMaxima(arreglo1));
		
		String palabra = "aloh";
		System.out.println(palabra + ": " + invertirArreglo(palabra));
		
		System.out.println(palindrome("anina"));
		
		System.out.println("Divide y Venceras: " + dividirVencer(arreglo1));
		
		System.out.println("Maximo: " + numMaxD(arreglo1));
		
//		System.out.println("Hanoi");
//		hanoi(7);
		
		System.out.println("Suma Pares: " + sumaPares(arreglo1));
		
		int posicion = 6;
        int resultado = fibonacciRecursivo(posicion);
        System.out.println(resultado);
		
        int a = 254; //400 + 50 + 2
        System.out.println(invertirNum(a, 2));
        
        // Tarea
        
        int[] numeros = {1,2,3,4,5,6,7,8,9,10};
		int[] pares = pares(numeros);
		for (int i = 0; i < pares.length; i++) {
			System.out.print(pares[i] + "\t");
		}
	}
	
	// No es recursividad, Optimizacion del Codigo
	
		public static int subsecuenciaSumaMaxima(int[] a) {
		    int sumaActual = 0;
		    int sumaMax = 0;
		    int secIni = 0;
		    int secFin = 0;
		    int secIniActual = 0;

		    for (int i = 0; i < a.length; i++) {
		        sumaActual += a[i];
		        if (sumaActual > sumaMax) {
		            sumaMax = sumaActual;
		            secIni = secIniActual;
		            secFin = i;
		        }
		        if (sumaActual < 0) {
		            sumaActual = 0;
		            secIniActual = i + 1;
		        }
		    }
//		    System.out.println("Inicial: " + secIni);
//	        System.out.println("Final: " + secFin);
		    return sumaMax;
		}
}
