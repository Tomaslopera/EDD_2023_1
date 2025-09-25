import java.util.Arrays;
import java.util.Iterator;
import java.util.Random;



public class Ordenamiento {
	
	// BubbleSort
	
	public static void bubbleSort(int[] a){ 
		for (int i = 0; i < a.length - 1; i++) { 
			for (int j = 0; j < a.length - 1 - i; j++) {
				if (a[j + 1] < a[j]) {
					int temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
				}
			}
		}
	}
	
	// Comparable - No importa lo que entre (Objetos)
	
	public static void bubbleSort(Comparable[] a) { 
		for (int i = 0; i < a.length - 1; i++) {
			for (int j = 0; j < a.length - 1 - i; j++) {
				if (a[j + 1].compareTo(a[j]) < 0) {
					Comparable temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
				}
			}
		}
	}
	
	// BubbleSort Mejorado (Para cuando está organizado)
	
	public static void bubbleSort1(Comparable[] a) { 
		int i = 0;
		boolean flag = true;
		
		while(flag && i < a.length - 1) {
			flag = false;
			for (int j = 0; j < a.length - 1 - i; j++) {
				if (a[j + 1].compareTo(a[j]) < 0) {
					Comparable temp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = temp;
					flag = true;
				}
			}
			i++;
		}
	}
	
	// Seleccion Directa
	
	public static void selectionSort(Comparable[] a) {
		for (int i = 0; i < a.length - 1; i++) {
			int im = i;
			for (int j = i + 1; j < a.length; j++) {
				if (a[j].compareTo(a[im]) < 0)
					im = j;
			}
			Comparable temp = a[i];
			a[i] = a[im];
			a[im] = temp;
		}
	}
	
	// Inserción Directa
	
	public static void insertSort(Comparable[] a) {
		for (int i = 1; i < a.length; i++) {
			Comparable temp = a[i]; // el que quiero insertar
			int j = i;
			while (j > 0 && temp.compareTo(a[j - 1]) < 0) {
				a[j] = a[j - 1];
				j--;
			}
			a[j] = temp;
		}
	}
	
	//QuickSort
	
	public static void quickSort(Comparable[] a) {
		quickSort(a, 0, a.length - 1);
	}
	
	private static void quickSort(Comparable[] a, int inicio, int fin) {
		if (fin <= inicio)
			return;
		else {
			Comparable pivote = a[fin];
			int i = inicio - 1;
			int j = fin;
			Comparable temp;
			while (i < j) {		// busca un elemento mayor que pivote, si no para en el pivote (el último)
				while (a[++i].compareTo(pivote) < 0); // se busca un elemento menor que el pivote, si no lo hay, para en el primero
				while (j > inicio && pivote.compareTo(a[--j]) < 0);
				if (i < j) {	// se intercambian los elementos
					temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			} 	
			// se sale del ciclo cuando la i>=j, si se cruzan los índices en i hay un
			// elemento mayor que el pivote, la posición correcta del pivote es i deben
			// intercambiarse
			temp = a[i];
			a[i] = a[fin]; // el pivote está en fin
			a[fin] = temp;
			int partition = i;
			quickSort(a, inicio, partition - 1);
			quickSort(a, partition + 1, fin);
		}
	}
	
	// QuickSort (Para cuando está ordenado)
	
	public static boolean ordenado(Comparable[] a) {
		int i = 0;
		while (i < a.length-1) {
			if (a[i].compareTo(a[i+1]) > 0)
				return false;
			i++;
		}
		return true;
	}
	
	public static boolean ordenado(Comparable[] a, int i, int j) {
		while (i < j-1) {
			if (a[i].compareTo(a[i+1]) > 0)
				return false;
			i++;
		}
		return true;
	}
	
	public static void quickSort1(Comparable[] a) {
		quickSort1(a, 0, a.length - 1);
	}
	
	public static void quickSort1(Comparable[] a, int inicio, int fin) {
		//ya no quedan mas subsecuencias por organizar
		if (fin <= inicio)
			return;
		else {
			
			Comparable pivote = a[fin];
			int i = inicio - 1;
			int j = fin;
			Comparable temp;
			
			while (i < j) {
				while(a[++i].compareTo(pivote)<0);
				
				while (j > inicio && pivote.compareTo(a[--j])<0);
				if (i<j) {
					temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
			
			temp = a[i];
			a[i] = a[fin];
			a[fin] = temp;
		
			if(ordenado(a)) {
				return;
			}
			
			int partition = i;
			quickSort(a, inicio, partition-1);
			quickSort(a, partition+1, fin);
		}
	}
	
	// QuickSort Pivote Aleatorio

	public static void quickSortRandom(Comparable[] array) {
		quickSortRandom(array, 0, array.length - 1);
	}

	private static void quickSortRandom(Comparable[] a, int inicio, int fin) {
		Random r = new Random();
		
		if (fin <= inicio)
			return;
		else {
			int indexPivote = r.nextInt((fin - inicio)) + inicio;
//			System.out.println("Pivote: " + a[indexPivote]);
			Comparable pivote = a[indexPivote];
			int i = inicio - 1;
			int j = fin;
			Comparable temp;
			
			while (i < j) {		// busca un elemento mayor que pivote, si no para en el pivote (el último)
				while (i < fin && a[++i].compareTo(pivote) <= 0); // se busca un elemento menor que el pivote, si no lo hay, para en el primero
				while (j > inicio && pivote.compareTo(a[--j]) < 0);
				if (i < j) {	// se intercambian los elementos
					temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			} 	
			// se sale del ciclo cuando la i>=j, si se cruzan los índices en i hay un
			// elemento mayor que el pivote, la posición correcta del pivote es i deben
			// intercambiarse
			
			int partition = i;
			if(i > indexPivote) {
				partition = j;
			}
			if (i >= indexPivote && j <= indexPivote) {
				partition = indexPivote;
			} else {
				temp = a[partition];
				a[partition] = a[indexPivote]; // el pivote está en fin
				a[indexPivote] = temp;
			}
			quickSortRandom(a, inicio, partition - 1);
			quickSortRandom(a, partition + 1, fin);
			
		}
	}

	
	// MergeSort
	
	public static Comparable[] mergeSort1(Comparable[] a) throws Exception {
		return mergeSort1(a, 0, a.length-1);
	}

	private static Comparable[] mergeSort1(Comparable[] a, int inicio, int fin) throws Exception {
		if (inicio == fin) {
			return new Comparable[] {a[inicio]};
		} else {
			Comparable[] lista1 = mergeSort1(a, inicio, (inicio+fin)/2);
			Comparable[] lista2 = mergeSort1(a, (inicio+fin)/2 + 1, fin);
			return merge(lista1, lista2);
		}
	}

	public static Comparable[] merge(Comparable[] lista1, Comparable[] lista2) throws Exception {
		if(lista1 == null || lista2 == null)
			throw new Exception("Una lista esta vacia");
		
		Comparable[] result = new Comparable[lista1.length + lista2.length];
		int i = 0, j = 0;
		
		while(i < lista1.length && j < lista2.length)
			result[i + j] = (lista1[i].compareTo(lista2[j]) <= 0)? lista1[i++]:lista2[j++];
		
		for(int k = i; k < lista1.length; k++)
			result[k+j] = lista1[k];
		
		for(int k = j; k < lista2.length; k++)
			result[k+i] = lista2[k];
		
		return result;
	}
	
	public static void printLista(Comparable[] p) {
		if (p != null) {
			for (Comparable i : p) {
				System.out.println(i + " ");
			}
		}
	}
	
	
	public static void main(String[] args) {
		Persona2 p1 = new Persona2("Marcela", 24);
		Persona2 p2 = new Persona2("Oscar", 21);
		Persona2 p3 = new Persona2("Marcela", 20);
		Persona2 p4 = new Persona2("Andres", 26);
		Persona2 p5 = new Persona2("Oscar", 30);
		Persona2 p6 = new Persona2("Nadia", 21);
		Persona2 p7 = new Persona2("Juan", 23);
		Persona2 p8 = new Persona2("Oscar", 27);
		Persona2 p9 = new Persona2("Oscar", 19);
		Persona2 p10 = new Persona2("Miguel", 29);
		Persona2 p11 = new Persona2("Andres", 32);
		Persona2[] listaP = {p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11};
		
		printLista(listaP);
		System.out.println("------------------------");
		Persona2[] listaTempP = Arrays.copyOf(listaP, listaP.length);
//		bubbleSort1(listaTempP);
//		selectionSort(listaTempP);
//		insertSort(listaTempP);
		quickSort1(listaTempP);
//		try {
//			mergeSort1(listaTempP);
//		} catch (Exception e1) {
//			// TODO Auto-generated catch block
//			System.out.println(e1.getMessage());
//		}
		printLista(listaTempP);
		
		System.out.println("----------------");
		
		int N = 50000;
		Random r = new Random();
		Integer[] lista = new Integer[N];
		for (int i = 0; i < N; i++) {
//			lista[i] = r.nextInt();
//			lista[i] = N - i;
			lista[i] = i;
		}
		
		Integer[] listaTemp = Arrays.copyOf(lista, lista.length);
		long timeInicio;
		long timeFin;
		
		timeInicio = System.currentTimeMillis();
		bubbleSort(listaTemp);
		timeFin = System.currentTimeMillis();
		System.out.println("BubbleSort: " + (timeFin - timeInicio));
		
		listaTemp = Arrays.copyOf(lista, lista.length);
		timeInicio = System.currentTimeMillis();
		bubbleSort1(listaTemp);
		timeFin = System.currentTimeMillis();
		System.out.println("BubbleSort Plus: " + (timeFin - timeInicio));
		
		listaTemp = Arrays.copyOf(lista, lista.length);
		timeInicio = System.currentTimeMillis();
		selectionSort(listaTemp);
		timeFin = System.currentTimeMillis();
		System.out.println("SelectionSort: " + (timeFin - timeInicio));
		
		listaTemp = Arrays.copyOf(lista, lista.length);
		timeInicio = System.currentTimeMillis();
		insertSort(listaTemp);
		timeFin = System.currentTimeMillis();
		System.out.println("InsertSort: " + (timeFin - timeInicio));
		
		listaTemp = Arrays.copyOf(lista, lista.length);
		timeInicio = System.currentTimeMillis();
		quickSort(listaTemp);
		timeFin = System.currentTimeMillis();
		System.out.println("QuickSort: " + (timeFin - timeInicio));
		
		listaTemp = Arrays.copyOf(lista, lista.length);
		timeInicio = System.currentTimeMillis();
		quickSort1(listaTemp);
		timeFin = System.currentTimeMillis();
		System.out.println("QuickSort Plus: " + (timeFin - timeInicio));
		
		listaTemp = Arrays.copyOf(lista, lista.length);
		timeInicio = System.currentTimeMillis();
		try {
			mergeSort1(listaTemp);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		timeFin = System.currentTimeMillis();
		System.out.println("MergeSort: " + (timeFin - timeInicio));
		
	}

}
